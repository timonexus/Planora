class Pages_TB{

    pages = [
        { kategorieName: "übersicht", kategorieLabel: "Übersicht", pages: [
            { pageName: "dashboard", pageLabel: "Dashboard", pageIcon: "dashboard", page: new DashboardPage_TB()},
            { pageName: "kalendar", pageLabel: "Kalendar", pageIcon: "calendar", page: new KalenderPage_TB()}
        ]}
    ];

    getPages() {
        return this.pages;
    }
}