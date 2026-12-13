
class ThemenkategoriePage extends BasePage {

    constructor() {
        super(
            "Themenkategorie",
            ""
        );

        this.search = "";
        this.selectedIds = new Set();

        this.cleanSearchfield = null;
        this.table = null;

        this.themenkategorieSavedListener = null;
    }


    render() {

        return `
            <div class="pageHeader">

                <div class="pageHeader_title">
                    <h1>${this.title}</h1>
                </div>

                <div class="pageHeader_actionButton" id="new_themenkategorie">
                    <div class="pageHeader_actionButton_icon">
                        <svg viewBox="0 0 24 24">
                            <path d="M12 5v14M5 12h14"/>
                        </svg>
                    </div>
                    <p>Neue Themenkategorie</p>
                </div>

            </div>

            <div class="toolbar">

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
                        <svg viewBox="0 0 24 24">
                            <path d="m6 6 12 12M18 6 6 18"/>
                        </svg>
                    </div>

                </div>

            </div>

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

                            <th>Kategoriename</th>
                            <th>Themenanzahl</th>
                            <th></th>

                        </tr>
                    </thead>

                    <tbody id="table-body"></tbody>

                </table>

            </div>

            <div id="bulk-action-bar" class="bulk-action-bar" hidden>

                <div class="bulk-action-info">
                    <span id="selected-count">0</span>
                    <span>Themenkategorien ausgewählt</span>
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


    // --------------------------------------------------
    // INITIALISIERUNG
    // --------------------------------------------------

    onEnter(container) {

        super.onEnter(container);

        this.initializeEventListeners();

        this.cleanSearchfield = new CleanSearchfield(this.content);
        this.cleanSearchfield.initialize();

        this.table = new ThemenkategorieTable(
            this.content.querySelector("#table-body"),
            this.content.querySelector("#select-all"),

            (themenkategorie) => {

                window.app.formularViewer.open(
                    "addThemenkategorie",
                    this,
                    themenkategorie
                );

            }
        );

        // Änderungen aus dem Formular erkennen
        this.themenkategorieSavedListener = () => {
            this.refreshTable();
        };

        window.addEventListener(
            "planora:themenkategorie-saved",
            this.themenkategorieSavedListener
        );

        this.refreshTable();
    }


    // --------------------------------------------------
    // EVENT LISTENER
    // --------------------------------------------------

    initializeEventListeners() {

        const searchfield =
            this.content.querySelector("#search_inputfield");

        const clearButton =
            this.content.querySelector("#search_iconClose_container");

        const addButton =
            this.content.querySelector("#new_themenkategorie");

        const selectAll =
            this.content.querySelector("#select-all");

        const tableBody =
            this.content.querySelector("#table-body");

        const clearSelectionButton =
            this.content.querySelector("#clear-selection");

        const deleteSelectedButton =
            this.content.querySelector("#delete-selected");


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


        // Neue Themenkategorie
        addButton.addEventListener("click", () => {

            window.app.formularViewer.open(
                "addThemenkategorie",
                this
            );

        });


        // Alle sichtbaren Einträge auswählen
        selectAll.addEventListener("change", () => {

            const checkboxes =
                tableBody.querySelectorAll(".row-checkbox");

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


        // Einzelne Einträge auswählen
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


        // Auswahl aufheben
        clearSelectionButton.addEventListener("click", () => {

            this.clearSelection();

        });


        // Mehrfach löschen
        deleteSelectedButton.addEventListener("click", () => {

            this.deleteSelected();

        });

    }


    // --------------------------------------------------
    // SUCHE UND AKTUALISIERUNG
    // --------------------------------------------------

    update() {

        if (!this.table) return;

        this.table.setSearch(this.search);

        this.updateSelection();

    }


    // --------------------------------------------------
    // AUSWAHL
    // --------------------------------------------------

    updateSelectAllCheckbox() {

        const selectAll =
            this.content.querySelector("#select-all");

        if (!selectAll) return;

        const checkboxes =
            this.content.querySelectorAll(
                "#table-body .row-checkbox"
            );

        const total = checkboxes.length;

        const selected = [...checkboxes].filter(
            checkbox => checkbox.checked
        ).length;

        selectAll.disabled = total === 0;

        selectAll.checked =
            total > 0 && selected === total;

        selectAll.indeterminate =
            selected > 0 && selected < total;

    }


    updateSelection() {

        const count = this.selectedIds.size;

        const actionBar =
            this.content.querySelector("#bulk-action-bar");

        const countElement =
            this.content.querySelector("#selected-count");

        if (!actionBar || !countElement) return;

        actionBar.hidden = count === 0;

        countElement.textContent = count;

        this.updateSelectAllCheckbox();

    }


    clearSelection() {

        this.selectedIds.clear();

        this.table.setSelectedIds(this.selectedIds);

        this.updateSelection();

    }


    // --------------------------------------------------
    // LÖSCHEN
    // --------------------------------------------------

    async deleteSelected() {

        const ids = [...this.selectedIds];

        if (ids.length === 0) return;

        const confirmed = confirm(
            `Möchtest du wirklich ${ids.length} Themenkategorien löschen?`
        );

        if (!confirmed) return;

        try {

            await Promise.all(
                ids.map(id =>
                    Api.deleteThemenkategorie({ id })
                )
            );

            this.selectedIds.clear();

            await this.refreshTable();

        } catch (error) {

            console.error(
                "[ThemenkategoriePage] Mehrfachlöschen fehlgeschlagen:",
                error
            );

            alert(
                "Die Themenkategorien konnten möglicherweise nicht vollständig gelöscht werden."
            );

            await this.refreshTable();

        }

    }


    // --------------------------------------------------
    // DATEN AKTUALISIEREN
    // --------------------------------------------------

    async refreshTable() {

        if (!this.table) return;

        // Aktuellen Zustand vor dem Neuladen übernehmen
        this.table.search = this.search;
        this.table.selectedIds = new Set(this.selectedIds);

        await this.table.initialize();

        this.updateSelection();

    }


    // --------------------------------------------------
    // AUFRÄUMEN
    // --------------------------------------------------

    onExit() {

        if (this.themenkategorieSavedListener) {

            window.removeEventListener(
                "planora:themenkategorie-saved",
                this.themenkategorieSavedListener
            );

            this.themenkategorieSavedListener = null;

        }

        this.table = null;
        this.cleanSearchfield = null;

    }

}
