class PageManager_TB{

    pages = [
        { kategorieName: "übersicht", kategorieLabel: "Übersicht", pages: [
            { pageName: "dashboard", pageLabel: "Dashboard", pageIcon: "dashboard", page: new DashboardPage_TB()},
            { pageName: "kalendar", pageLabel: "Kalendar", pageIcon: "calendar", page: new DashboardPage_TB()}
        ]}
    ];

    navigationContainer = "";

    html = "";

    constructor(nNavigationContainer){
        this.navigationContainer = nNavigationContainer;
    }

    fillNavigation(){
        this.html = "";

        for (const category of this.pages){
            this.html += `
                <div class="sidebar_navigationGroup">
                    <p class="sidebar_navigationGroup_title">
                        ${category.kategorieLabel}
                    </p>
            `;

            for (const page of category.pages) {
                this.html += `
                    <div class="sidebar_navigationElement" data-page="${page.pageName}">
                        <div class="sidebar_navigationElement_icon">
                            ${IconLoader_TB.getIcon(page.pageIcon)}
                        </div>
                        <div class="sidebar_navigationElement_text">
                            <p>${page.pageLabel}</p>
                        </div>
                    </div>
                `;
            }

            this.html += "</div>"
        }

        this.navigationContainer.innerHTML = this.html;
    }
}