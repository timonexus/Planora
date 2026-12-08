class DashboardPage extends BasePage{

    constructor(){
        super("Startseite", "");
    }

    render() {
        const hour = new Date().getHours();
        this.title = hour < 11 ? "Guten Morgen" : hour < 18 ? "Guten Tag" : "Guten Abend";
        this.description = new Intl.DateTimeFormat("de-DE", {
            weekday: "long", day: "numeric", month: "long", year: "numeric"
        }).format(new Date());

        return super.render();
    }
    
}