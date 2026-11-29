class PageRegistry {

    static getGroups() {
        return [
            {
                name: "overview",
                label: "ÜBERSICHT",
                pages: [
                    {
                        name: "dashboard",
                        label: "Startseite",
                        icon: "home",
                        page: new DashboardPage()
                    },
                    {
                        name: "calendar",
                        label: "Kalender",
                        icon: "calendar",
                        page: new CalendarPage()
                    }
                ]
            },
            {
                name: "management",
                label: "VERWALTUNG",
                pages: []
            }
        ];
    }

}