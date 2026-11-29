class TrainingsPage extends BasePage {

    constructor() {
        super(
            "Ausbildungen",
            "Plane und verwalte deine Ausbildungen."
        );
    }

    render() {
        return super.render(`
            <div class="welcome-card">
                <h3>Ausbildungsverwaltung</h3>
                <p>Hier werden später deine geplanten Ausbildungen angezeigt.</p>
            </div>
        `);
    }

}