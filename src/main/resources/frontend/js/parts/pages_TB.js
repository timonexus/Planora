class Pages_TB{

    pages = [
        { kategorieName: "übersicht", kategorieLabel: "Übersicht", pages: [
            { pageName: "dashboard", pageLabel: "Dashboard", pageIcon: "dashboard", page: new DashboardPage_TB()},
            { pageName: "kalendar", pageLabel: "Kalendar", pageIcon: "calendar", page: new KalenderPage_TB()}
        ]},
        { kategorieName: "verwaltung", kategorieLabel: "Verwaltung", pages: [
            { pageName: "abzeichen", pageLabel: "Leistungsabzeichen", pageIcon: "calendar", page: new AbzeichenPage_TB()}
        ]}
    ];

    getPages() {
        return this.pages;
    }
}