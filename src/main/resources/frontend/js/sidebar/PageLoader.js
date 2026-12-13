
class PageLoader {

    constructor(containerId = "page_container") {
        this.container = document.getElementById(containerId);

        this.groups = PageRegistry.getGroups() ?? [];

        this.currentPage = null;
    }

    loadPage(pageName) {

        if (!this.container) {
            console.error("[PageLoader] Page-Container nicht gefunden.");
            return;
        }

        // Seite im PageRegistry suchen
        const pageData = this.groups
            .flatMap(group => group.pages ?? [])
            .find(page => page.name === pageName);

        if (!pageData) {
            console.warn(`[PageLoader] Seite '${pageName}' nicht gefunden.`);
            return;
        }

        const page = pageData.page;

        if (!page || typeof page.render !== "function") {
            console.error(`[PageLoader] Seite '${pageName}' besitzt keine render()-Methode.`);
            return;
        }

        // Bisherige Seite verlassen
        if (this.currentPage?.onLeave) {
            this.currentPage.onLeave();
        }

        // Neue Seite rendern
        this.container.innerHTML = `
            <div class="page-content">
                ${page.render()}
            </div>
        `;

        this.currentPage = page;

        // Neue Seite initialisieren
        if (page.onEnter) {
            page.onEnter(this.container);
        }
    }

    getCurrentPage() {
        return this.currentPage;
    }

}
