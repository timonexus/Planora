class PlanoraApplication {

    constructor() {
        this.pageGroups = PageRegistry.getGroups();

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
        this.pageGroups.forEach(group => {
            group.pages.forEach(entry => {
                this.pageManager.registerPage(
                    entry.name,
                    entry.page
                );
            });
        });
    }

    initialize() {
        this.navigation.initialize(this.pageGroups);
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