class Navigation {

    constructor() {
        this.groups = [];
        this.loadGroups();

        this.navigationContainer = document.getElementById("sidebar_navigation");
        this.fillNavigation();
    }

    loadGroups() {
        this.groups = PageRegistry.getGroups();
    }

    fillNavigation() {
        this.loadGroups();
        this.groups.forEach(data => {
            this.navigationContainer.innerHTML = `
                <div class="sidebar_navigation_group">
                    <span class="sidebar_navigation_group_title" id="${data.name}">${data.label}</span>
                    <div class="sidebar_navigation_group_pages">
                        ${this.createPages(data.pages)}
                    </div>
                </div>
            `;

        });

    }

    createPages(pages = []) {

        return pages.map(page => `
            <div class="sidebar_navigation_page" data-page="${page.name}">
                <span>${page.label}</span>
            </div>
        `).join("");

    }

    getGroups() {
        return this.groups;
    }
}