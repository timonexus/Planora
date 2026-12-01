class PlanoraApplication {

    constructor() {
        this.pageEntries = PageRegistry.getPages();

        this.pageManager = new PageManager(
            document.getElementById("page-container")
        );

        this.navigation = new Navigation(
            document.getElementById("sidebar-navigation"),
            pageName => this.openPage(pageName)
        );

        this.registerPages();
    }

    registerPages() {
        this.pageEntries.forEach(entry => {
            if (entry.page !== null) {
                this.pageManager.registerPage(
                    entry.name,
                    entry.page
                );
            }
        });
    }

    initialize() {
        this.navigation.initialize(
            this.pageEntries.filter(entry => entry.page !== null)
        );

        this.openPage("dashboard");
    }

    openPage(pageName) {
        this.pageManager.showPage(pageName);

        if (this.pageManager.currentPage === pageName) {
            this.navigation.setActiveItem(pageName);
        }
    }

}

const application = new PlanoraApplication();

application.initialize();