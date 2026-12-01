class CalendarPage extends BasePage {

    constructor() {
        super(
            "Kalender",
            "Behalte deine anstehenden Ausbildungen im Überblick."
        );
    }

    render() {
        return super.render(`
            <div class="welcome-card">
                <h3>Dein Kalender</h3>
                <p>Hier werden später deine geplanten Ausbildungen angezeigt.</p>
            </div>
        `);
    }

}