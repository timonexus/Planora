class DienstPage extends BasePage {

    constructor() {
        super(
            "Dienste",
            "Plane Dienste und erfasse die Anwesenheit deiner Ausbilder."
        );

        this.dienste = [];
        this.filter = "all";
        this.search = "";
    }

    render() {
        return super.render(
            "",
            `<button class="btn btn-primary" id="new-duty">
                ${IconManager.getIcon("plus")} Neuer Dienst
            </button>`
        );
    }

    onEnter(root) {
        super.onEnter(root);

        this.buildLayout();
    }

    onLeave() {
        super.onLeave();
    }

    // --------------------------------------------------
    // Layout
    // --------------------------------------------------

    buildLayout() {

        this.content.innerHTML = `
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

                <!-- Filter -->
                <div class="waehler" id="waehler">

                    <div class="waehler_wahlfeld active" data-filter="all">
                        <p>Alle</p>
                    </div>

                    <div class="waehler_wahlfeld" data-filter="upcoming">
                        <p>Kommende</p>
                    </div>

                    <div class="waehler_wahlfeld" data-filter="past">
                        <p>Vergangene</p>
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
                            <th>Datum</th>
                            <th>Kleine</th>
                            <th>Große</th>
                            <th>Betreueranzahl</th>
                        </tr>
                    </thead>

                    <tbody id="table-body">
                        <!-- JavaScript fügt hier Zeilen ein -->
                    </tbody>
                </table>
            </div>
        `;

    this.table = new DataTable(
        this.content.querySelector("#table-body")
    );

    this.table.initialize();

        this.initializeEventListeners();

        this.cleanSearchfield = new CleanSearchfield(this.content);
        this.cleanSearchfield.initialize();
    }


    // --------------------------------------------------
    // EventListener
    // --------------------------------------------------

    initializeEventListeners() {

        // Suchfeld
        const searchfield = this.content.querySelector("#search_inputfield");

        searchfield.addEventListener("input", event => {

            this.search = event.target.value.trim().toLowerCase();

            this.update();
        });


        // Suchfeld leeren
        const clearButton = this.content.querySelector("#search_iconClose_container");

        clearButton.addEventListener("click", () => {

            searchfield.value = "";
            searchfield.focus();

            this.search = "";

            this.update();
        });


        // Selector
        const selector = this.content.querySelector("#waehler");

        selector.addEventListener("click", event => {

            const selectedOption = event.target.closest("[data-filter]");

            if (!selectedOption) {
                return;
            }

            this.filter = selectedOption.dataset.filter;

            selector.querySelectorAll("[data-filter]").forEach(option => {

                option.classList.toggle(
                    "active",
                    option === selectedOption
                );

            });

            this.update();
        });

    }


    // --------------------------------------------------
    // Aktualisierung
    // --------------------------------------------------

    update() {

        // Hier kommt später die Filter- und Suchlogik hinein.
        // Anschließend wird die Tabelle mit den gefilterten
        // Diensten aktualisiert.

    }

}