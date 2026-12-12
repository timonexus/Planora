
class DashboardPage extends BasePage {

    constructor() {
        super(
            "Dienste",
            "Plane Dienste und erfasse die Anwesenheit deiner Ausbilder."
        );

        this.search = "";
        this.filter = "all";

        this.dienste = [];

        this.cleanSearchfield = null;
    }

    render() {

        return `
            <h1> Dashboard </h1>
        `;
    }

    // Wird nach dem Einfügen des HTML aufgerufen
    onEnter(container) {
        super.onEnter(container);
    }

    update() {

        console.log("[DienstPage] Aktualisiere Tabelle");

        // Hier folgen später:
        // 1. Dienste filtern
        // 2. Suchbegriff anwenden
        // 3. Tabelle neu rendern

    }

    onLeave() {
        super.onLeave();
        this.cleanSearchfield = null;
    }

}
