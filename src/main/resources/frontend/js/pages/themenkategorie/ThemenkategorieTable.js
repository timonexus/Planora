
class ThemenkategorieTable extends Table {

    constructor(nContainer, nSelectAllCheckbox, onRowClick = null) {

        super(nContainer, nSelectAllCheckbox);

        this.data = [];
        this.search = "";

        this.onRowClick = onRowClick;

        this.selectedIds = new Set();
    }


    // =================================
    // INITIALISIERUNG
    // =================================

    async initialize() {

        try {

            this.data = await Api.loadThemenkategorien();

            this.render();

        } catch (error) {

            console.error(
                "[ThemenkategorieTable] Fehler beim Laden:",
                error
            );

        }
    }


    // =================================
    // SUCHE
    // =================================

    setSearch(search) {

        this.search = search.trim().toLowerCase();

        this.render();
    }


    // =================================
    // AUSWAHL
    // =================================

    setSelectedIds(ids) {

        this.selectedIds = new Set(ids);

        this.render();
    }


    // =================================
    // RENDER
    // =================================

    render() {

        this.container.innerHTML = "";

        const filteredData = this.data.filter(item =>
            (item.themenkategorieName ?? "")
                .toLowerCase()
                .includes(this.search)
        );


        // Keine Ergebnisse
        if (filteredData.length === 0) {

            const row = document.createElement("tr");
            const cell = document.createElement("td");

            cell.colSpan = 4;
            cell.className = "table-empty";

            cell.textContent = this.search
                ? "Keine passenden Themenkategorien gefunden."
                : "Keine Themenkategorien vorhanden.";

            row.appendChild(cell);

            this.container.appendChild(row);

            return;
        }


        filteredData.forEach(item => {

            const row = document.createElement("tr");


            // =================================
            // CHECKBOX
            // =================================

            const checkboxCell = document.createElement("td");

            checkboxCell.className = "checkbox-column";

            const id = Number(item.id);
            const isSelected = this.selectedIds.has(id);

            checkboxCell.innerHTML = `
                <label class="custom-checkbox">
                    <input
                        type="checkbox"
                        class="row-checkbox"
                        value="${item.id}"
                        ${isSelected ? "checked" : ""}
                    >
                    <span class="checkmark"></span>
                </label>
            `;

            if (isSelected) {
                row.classList.add("selected");
            }


            // =================================
            // KATEGORIENAME
            // =================================

            const nameCell = document.createElement("td");

            nameCell.textContent = item.themenkategorieName ?? "";


            // =================================
            // THEMENANZAHL
            // =================================

            const topicsCell = document.createElement("td");

            topicsCell.textContent = "0";


            // =================================
            // DELETE
            // =================================

            const deleteBtn = document.createElement("td");

            deleteBtn.id = "deleteIconColumn";

            deleteBtn.innerHTML = `
                <div class="deleteIcon">
                    <svg xmlns="http://www.w3.org/2000/svg"
                         viewBox="1 1 18 18"
                         height="18px"
                         width="18px"
                         fill="#E0E0E0">
                        <path d="M6.5,17q-0.62,0-1.06-0.44T5,15.5V5.5H4V4H8V3h4V4h4V5.5H15v9.99q0,0.63-0.44,1.07T13.5,17h-7Zm7-11.5h-7v10h7V5.5ZM8,14H9.5V7H8v7Zm2.5,0H12V7H10.5v7Zm-4-8.5v10V5.5Z"/>
                    </svg>
                </div>
            `;


            // =================================
            // ROW ZUSAMMENSETZEN
            // =================================

            row.append(
                checkboxCell,
                nameCell,
                topicsCell,
                deleteBtn
            );


            // =================================
            // ROW CLICK
            // =================================

            row.addEventListener("click", event => {

                if (
                    event.target.closest(".checkbox-column") ||
                    event.target.closest(".deleteIcon")
                ) {
                    return;
                }

                this.onRowClick?.({
                    id: item.id,
                    themenkategorieName: item.themenkategorieName
                });

            });


            // =================================
            // DELETE
            // =================================

            deleteBtn.addEventListener("click", async event => {

                event.stopPropagation();

                const confirmed = confirm(
                    `Möchtest du die Themenkategorie "${item.themenkategorieName}" wirklich löschen?`
                );

                if (!confirmed) return;

                try {

                    await Api.deleteThemenkategorie({
                        id: item.id
                    });

                    this.selectedIds.delete(id);

                    await this.initialize();

                    this.setSelectedIds(this.selectedIds);

                } catch (error) {

                    console.error(
                        "[ThemenkategorieTable] Löschen fehlgeschlagen:",
                        error
                    );

                    alert(
                        "Die Themenkategorie konnte nicht gelöscht werden."
                    );

                }

            });


            this.container.appendChild(row);

        });

    }

}
