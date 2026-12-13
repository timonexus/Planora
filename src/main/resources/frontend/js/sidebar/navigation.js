class Navigation {

    constructor(pageLoader) {
        this.pageLoader = pageLoader;
        this.groups = [];
        this.navigationContainer = document.getElementById("sidebar_navigation");

        this.loadGroups();
        this.fillNavigation();
        this.initializeEventListeners();

        this.setDefaultPage("dashboard");
    }

    loadGroups() {
        this.groups = PageRegistry.getGroups();
    }

    fillNavigation() {

        this.navigationContainer.innerHTML = this.groups
            .map(data => `
                <div class="sidebar_navigation_group">

                    <span class="sidebar_navigation_group_title">
                        ${data.label}
                    </span>

                    <div class="sidebar_navigation_group_pages">
                        ${this.createPages(data.pages)}
                    </div>

                </div>
            `)
            .join("");
    }

    createPages(pages = []) {

        return pages.map(page => `
            <div class="sidebar_navigation_page" data-page="${page.name}">
                <div class="navigation_icon">
                    ${IconLoader.loadIcon(page.icon)}
                </div>
                <span>${page.label}</span>
            </div>
        `).join("");

    }

    initializeEventListeners() {

        this.navigationContainer.addEventListener("click", event => {

            const page = event.target.closest(".sidebar_navigation_page");

            if (!page) return;

            this.setActivePage(page);
            this.pageLoader.loadPage(page.dataset.page);

        });

    }

    setActivePage(selectedPage) {
        this.navigationContainer.querySelectorAll(".sidebar_navigation_page.active").forEach(page => page.classList.remove("active"));
        selectedPage.classList.add("active");
    }

    setDefaultPage(pageName) {

        const defaultPage = this.navigationContainer.querySelector(
            `.sidebar_navigation_page[data-page="${pageName}"]`
        );

        if (!defaultPage) {
            console.warn(`[Navigation] Seite '${pageName}' nicht gefunden.`);
            return;
        }

        this.setActivePage(defaultPage);
        this.pageLoader.loadPage(pageName);
    }
    
    getGroups() {
        return this.groups;
    }
}