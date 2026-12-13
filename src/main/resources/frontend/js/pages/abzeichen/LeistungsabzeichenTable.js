
class LeistungsabzeichenTable extends Table {

    constructor(nContainer, nSelectAllCheckbox, onRowClick = null) {
        super(nContainer, nSelectAllCheckbox);

        this.data = [];
        this.search = "";
        this.onRowClick = onRowClick;
    }

    async initialize() {

        try {
            this.data = await Api.loadAbzeichen();
            this.render();

        } catch (error) {
            console.error(
                "[LeistungsabzeichenTable] Fehler beim Laden:",
                error
            );
        }
    }

    setSearch(search) {
        this.search = search.trim().toLowerCase();
        this.render();
    }

    render() {

        this.container.innerHTML = "";

        const filteredData = this.data.filter(item =>
            (item.abzeichenName ?? "")
                .toLowerCase()
                .includes(this.search)
        );

        if (filteredData.length === 0) {

            const row = document.createElement("tr");
            const cell = document.createElement("td");

            cell.colSpan = 4;
            cell.className = "table-empty";
            cell.textContent = this.search
                ? "Keine passenden Abzeichen gefunden."
                : "Keine Abzeichen vorhanden.";

            row.appendChild(cell);
            this.container.appendChild(row);

            return;
        }

        filteredData.forEach(item => {

            const row = document.createElement("tr");

            const checkboxCell = document.createElement("td");
            checkboxCell.className = "checkbox-column";

            checkboxCell.innerHTML = `
                <label class="custom-checkbox">
                    <input
                        type="checkbox"
                        class="row-checkbox"
                        value="${item.id}"
                    >
                    <span class="checkmark"></span>
                </label>
            `;

            const nameCell = document.createElement("td");
            nameCell.textContent = item.abzeichenName;

            const topicsCell = document.createElement("td");
            topicsCell.textContent = "0";

            const groupsCell = document.createElement("td");
            groupsCell.textContent = "0";

            const deleteBtn = document.createElement("td");
            deleteBtn.id = "deleteIconColumn"
            deleteBtn.innerHTML = `
                <div class="deleteIcon">
                    <svg  xmlns="http://www.w3.org/2000/svg" viewBox="1 1 18 18" height="18px" width="18px" fill="#E0E0E0"><path d="M6.5,17q-0.62,0-1.06-0.44T5,15.5V5.5H4V4H8V3h4V4h4V5.5H15v9.99q0,0.63-0.44,1.07T13.5,17h-7Zm7-11.5h-7v10h7V5.5ZM8,14H9.5V7H8v7Zm2.5,0H12V7H10.5v7Zm-4-8.5v10V5.5Z"/></svg>
                </div>
            `;

            row.append(
                checkboxCell,
                nameCell,
                topicsCell,
                groupsCell,
                deleteBtn
            );

            const checkbox = row.querySelector(".row-checkbox");

            checkbox.addEventListener("change", () => {
                row.classList.toggle("selected", checkbox.checked);
            });

            row.addEventListener("click", event => {

                if (event.target.closest(".checkbox-column") || event.target.closest(".deleteIcon")) {
                    return;
                }

                this.onRowClick?.({
                    id: item.id,
                    abzeichenName: item.abzeichenName
                });

            });


            deleteBtn.addEventListener("click", async event => {
                event.stopPropagation();

                const confirmed = confirm( `Möchtest du das Abzeichen "${item.abzeichenName}" wirklich löschen?`);

                if (!confirmed) return;

                try {
                    await Api.deleteAbzeichen({ id: item.id });

                    await this.initialize();

                } catch (error) {
                    console.error(
                        "[LeistungsabzeichenTable] Löschen fehlgeschlagen:",
                        error
                    );
                }
            });


            this.container.appendChild(row);
        });
    }
}
