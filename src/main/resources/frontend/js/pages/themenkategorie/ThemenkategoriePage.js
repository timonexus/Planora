class ThemenkategoriePage extends BasePage{

    constructor() {

        super(
            "Themenkategorie",
            ""
        );

        this.search = "";
        this.filter = "all";
        this.themenkategorien = [];
        this.cleanSearchfield = null;
    }

    render(){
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

                            <th>Kategoriename</th>
                            <th>Themenanzahl</th>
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

        `
    }

    onEnter(container) {

        super.onEnter(container);

        this.initializeEventListeners();

        this.cleanSearchfield = new CleanSearchfield(this.content);
        this.cleanSearchfield.initialize();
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

        const addButton = this.content.querySelector("#new_themenkategorie");
        addButton.addEventListener("click", () => {
            window.app.formularViewer.open(
                "addThemenkategorie",
                this
            );
        });
    }
}