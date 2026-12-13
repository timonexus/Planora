
class LeistungsabzeichenPage extends BasePage {

    constructor(formularViewer) {

        super(
            "Leistungsabzeichen",
            "Plane Dienste und erfasse die Anwesenheit deiner Ausbilder."
        );

        this.formularViewer = formularViewer;

        this.search = "";
        this.filter = "all";
        this.dienste = [];
        this.cleanSearchfield = null;
    }

    render() {
        return `
            <div class="pageHeader">

                <div class="pageHeader_title">
                    <h1>${this.title}</h1>
                </div>

                <div class="pageHeader_actionButton" id="new-duty">
                    <div class="pageHeader_actionButton_icon">
                        <svg viewBox="0 0 24 24">
                            <path d="M12 5v14M5 12h14"/>
                        </svg>
                    </div>
                    <p>Neues Abzeichen</p>
                </div>

            </div>

            <div class="toolbar">

                <!-- Suchleiste -->
                <div class="search">

                    <div class="search_icon_container" id="search_iconSearch_container">
                        <svg xmlns="http://www.w3.org/2000/svg"
                             viewBox="0 0 24 24"
                             height="24px"
                             width="24px"
                             fill="#121212">
                            <path d="M19.6,21l-6.3-6.3q-0.75,0.6-1.72,0.95T9.5,16q-2.72,0-4.61-1.89Q3,12.23 3,9.5Q3,6.77 4.89,4.89T9.5,3t4.61,1.89T16,9.5q0,1.1-0.35,2.07T14.7,13.3L21,19.6L19.6,21ZM9.5,14q1.88,0 3.19-1.31T14,9.5T12.69,6.31T9.5,5T6.31,6.31T5,9.5t1.31,3.19T9.5,14Z"/>
                        </svg>
                    </div>

                    <input
                        class="search_input"
                        type="text"
                        placeholder="Suchen"
                        id="search_inputfield"
                    >

                    <div class="search_icon_container" id="search_iconClose_container">
                        <svg xmlns="http://www.w3.org/2000/svg"
                             viewBox="0 0 24 24"
                             height="24px"
                             width="24px"
                             fill="#121212">
                            <path d="M6.4,19L5,17.6L10.6,12L5,6.4L6.4,5L12,10.6L17.6,5L19,6.4L13.4,12L19,17.6L17.6,19L12,13.4L6.4,19Z"/>
                        </svg>
                    </div>

                </div>
            </div>

            <!-- Tabelle -->
            <div id="table-host">

                <table class="data-table">

                    <thead>
                        <tr>

                            <th class="checkbox-column">
                                <label class="custom-checkbox">
                                    <input type="checkbox" id="select-all">
                                    <span class="checkmark"></span>
                                </label>
                            </th>

                            <th>Abzeichen</th>
                            <th>Themenanzahl</th>
                            <th>Gruppenanzahl</th>

                            <th></th>

                        </tr>
                    </thead>

                    <tbody id="table-body">
                    </tbody>

                </table>

            </div>


            <div id="bulk-action-bar" class="bulk-action-bar" hidden>

                <div class="bulk-action-info">
                    <span id="selected-count">0</span>
                    <span>Abzeichen ausgewählt</span>
                </div>

                <div class="bulk-action-buttons">

                    <button id="clear-selection" class="bulk-button">
                        Auswahl aufheben
                    </button>

                    <button id="delete-selected" class="bulk-button bulk-button-danger">
                        <svg viewBox="1 1 18 18">
                            <path d="M6.5,17q-0.62,0-1.06-0.44T5,15.5V5.5H4V4H8V3h4V4h4V5.5H15v9.99q0,0.63-0.44,1.07T13.5,17h-7Zm7-11.5h-7v10h7V5.5Z"/>
                        </svg>
                        Löschen
                    </button>

                </div>

            </div>

        `;
    }

    // Wird nach dem Einfügen des HTML aufgerufen
    onEnter(container) {

        super.onEnter(container);

        this.initializeEventListeners();

        this.cleanSearchfield = new CleanSearchfield(this.content);
        this.cleanSearchfield.initialize();

        this.table = new LeistungsabzeichenTable(
            this.content.querySelector("#table-body"),
            this.content.querySelector("#select-all"),

            (abzeichen) => {

                window.app.formularViewer.open(
                    "addLeistungsabzeichen",
                    this,
                    abzeichen
                );

            }
        );

        this.abzeichenSavedListener = () => {
            this.refreshTable();
        };

        window.addEventListener(
            "planora:abzeichen-saved",
            this.abzeichenSavedListener
        );

        this.table.initialize();
    }


    initializeEventListeners() {

        const searchfield = this.content.querySelector("#search_inputfield");
        const clearButton = this.content.querySelector("#search_iconClose_container");
        const selectAllCheckbox = this.content.querySelector("#select-all");
        const tableBody = this.content.querySelector("#table-body");
        const selectAll = this.content.querySelector("#select-all");

        // Suche
        searchfield.addEventListener("input", event => {
            this.search = event.target.value;
            this.update();
        });

        // Suche zurücksetzen
        clearButton.addEventListener("click", () => {
            searchfield.value = "";
            this.search = "";
            this.update();
            searchfield.focus();
        });

        // Neues Abzeichen
        const addButton = this.content.querySelector("#new-duty");

        addButton.addEventListener("click", () => {
            window.app.formularViewer.open(
                "addLeistungsabzeichen",
                this
            );
        });

        // Alle sichtbaren Abzeichen auswählen
        selectAllCheckbox.addEventListener("change", () => {

            const checkboxes = tableBody.querySelectorAll(".row-checkbox");

            checkboxes.forEach(checkbox => {
                checkbox.checked = selectAllCheckbox.checked;

                const row = checkbox.closest("tr");
                row?.classList.toggle("selected", checkbox.checked);
            });

            this.updateSelectAllCheckbox();
        });

        // Änderungen einzelner Checkboxen beobachten
        tableBody.addEventListener("change", event => {

            if (!event.target.matches(".row-checkbox")) return;

            this.updateSelectAllCheckbox();
        });

        // Einzelne Checkbox
        tableBody.addEventListener("change", event => {

            if (!event.target.matches(".row-checkbox")) return;

            const checkbox = event.target;
            const id = Number(checkbox.value);

            if (checkbox.checked) {
                this.selectedIds.add(id);
            } else {
                this.selectedIds.delete(id);
            }

            this.table.setSelectedIds(this.selectedIds);

            this.updateSelection();
        });


        // Alle sichtbaren Einträge auswählen
        selectAll.addEventListener("change", () => {

            const checkboxes = tableBody.querySelectorAll(".row-checkbox");

            checkboxes.forEach(checkbox => {

                const id = Number(checkbox.value);

                if (selectAll.checked) {
                    this.selectedIds.add(id);
                } else {
                    this.selectedIds.delete(id);
                }

            });

            this.table.setSelectedIds(this.selectedIds);

            this.updateSelection();
        });


        // Auswahl aufheben
        this.content.querySelector("#clear-selection")
            .addEventListener("click", () => {
                this.clearSelection();
            });


        // Mehrfach löschen
        this.content.querySelector("#delete-selected")
            .addEventListener("click", () => {
                this.deleteSelected();
            });

    }


    updateSelectAllCheckbox() {

        const selectAllCheckbox = this.content.querySelector("#select-all");

        if (!selectAllCheckbox) return;

        const checkboxes = this.content.querySelectorAll(
            "#table-body .row-checkbox"
        );

        const total = checkboxes.length;

        const selected = [...checkboxes].filter(
            checkbox => checkbox.checked
        ).length;

        // Keine Einträge vorhanden
        selectAllCheckbox.disabled = total === 0;

        // Alle ausgewählt
        selectAllCheckbox.checked =
            total > 0 && selected === total;

        // Nur ein Teil ausgewählt
        selectAllCheckbox.indeterminate =
            selected > 0 && selected < total;
    }


    updateSelection() {

        const count = this.selectedIds.size;

        const actionBar = this.content.querySelector("#bulk-action-bar");
        const countElement = this.content.querySelector("#selected-count");

        actionBar.hidden = count === 0;
        countElement.textContent = count;

        this.updateSelectAllCheckbox();
    }


    updateSelectAllCheckbox() {

        const selectAll = this.content.querySelector("#select-all");

        if (!selectAll) return;

        const checkboxes = this.content.querySelectorAll(
            "#table-body .row-checkbox"
        );

        const total = checkboxes.length;

        const selected = [...checkboxes].filter(
            checkbox => checkbox.checked
        ).length;

        selectAll.disabled = total === 0;
        selectAll.checked = total > 0 && selected === total;
        selectAll.indeterminate = selected > 0 && selected < total;
    }


    clearSelection() {

        this.selectedIds.clear();

        this.table.setSelectedIds(this.selectedIds);

        this.updateSelection();
    }


    async deleteSelected() {

        const ids = [...this.selectedIds];

        if (ids.length === 0) return;

        const confirmed = confirm(
            `Möchtest du wirklich ${ids.length} Abzeichen löschen?`
        );

        if (!confirmed) return;

        try {

            // Alle ausgewählten Abzeichen löschen
            await Promise.all(
                ids.map(id => Api.deleteAbzeichen({ id }))
            );

            this.selectedIds.clear();

            await this.table.initialize();

            this.updateSelection();

        } catch (error) {

            console.error(
                "[LeistungsabzeichenPage] Mehrfachlöschen fehlgeschlagen:",
                error
            );

            alert("Einige Abzeichen konnten möglicherweise nicht gelöscht werden.");

            // Aktuelle Daten erneut laden
            await this.table.initialize();
            this.updateSelection();
        }
    }


    update() {

        if (!this.table) return;

        this.table.setSearch(this.search);

        this.updateSelectAllCheckbox();
    }

    onLeave() {

        super.onLeave();

        if (this.abzeichenSavedListener) {

            window.removeEventListener(
                "planora:abzeichen-saved",
                this.abzeichenSavedListener
            );

            this.abzeichenSavedListener = null;
        }

        this.cleanSearchfield = null;
    }


    async refreshTable() {

        await this.table.initialize();

        this.update();
    }

}
