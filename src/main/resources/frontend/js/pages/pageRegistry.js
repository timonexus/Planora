class PageRegistry{

    static getGroups() {
        return [
            {
                name : "overview",
                label: "ÜBERSICHT",
                pages : [
                    {name: "dashboard", label: "Startseite", icon: "home", page: new DashboardPage()},
                    {name: "calendar", label: "Kalender", icon: "kalendar", page: new KalendarPage()}
                ]
            },
            {
                name: "verwaltung",
                label: "VERWALTUNG",
                pages : [
                    {name: "dienste", label: "Dienste", icon: "dienste", page: new DienstPage()},
                    {name: "ausbildungen", label: "Leistungsabzeichen", icon: "leistungsabzeichen", page: new LeistungsabzeichenPage()},
                    {name: "themenkategorien", label: "Themenkategorien", icon: "themenkategorien", page: new ThemenkategoriePage()},
                    {name: "themen", label: "Themen", icon: "themen", page: new ThemenPage_TB()}
                ]
            }
        ]
    }
}