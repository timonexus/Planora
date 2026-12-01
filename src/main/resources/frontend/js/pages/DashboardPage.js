class DashboardPage extends BasePage {

    constructor() {
        super(
            "Startseite",
            "Deine Planung. Übersichtlich an einem Ort."
        );
    }

    render() {
        return super.render(`
            <div class="welcome-card">
                <h2>Willkommen bei Planora</h2>
                <p>Schön, dass du da bist.</p>
            </div>
        `);
    }

    onEnter() {
    console.log("Dashboard wurde geöffnet.");
    }

    onLeave() {
        console.log("Dashboard wurde verlassen.");
    }
}