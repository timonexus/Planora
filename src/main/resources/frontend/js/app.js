class PlanoraApplication {

    constructor() {
        this.groups = PageRegistry.getGroups();

        this.pageManager = new PageManager(document.getElementById("page-container"));

        this.navigation = new Navigation(document.getElementById("sidebar-navigation"), pageName => this.openPage(pageName));

        this.groups.forEach(group => {
            group.pages.forEach(entry => {
                this.pageManager.registerPage(entry.name, entry.page);
            });
        });

        window.addEventListener("planora:navigate", event => this.openPage(event.detail))
    }

    initialize(){
        this.navigation.initialize(this.groups);

        document.getElementById("demo-pill").hidden = false;

        this.openPage("dashboard");
    }

    openPage(pageName){
        this.pageManager.showPage(pageName);

        if(this.pageManager.currentPage === pageName){
            this.navigation.setActiveItem(pageName);
        }
    }
}

const application = new PlanoraApplication();
application.initialize();