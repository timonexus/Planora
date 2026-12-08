class CalendarPage extends BasePage{
    
    constructor(){
        super("Kalender", "");
    }

    render() {
        const hour = new Date().getHours();
        this.title = "Kalender";
        this.description = new Intl.DateTimeFormat("de-DE", {
            weekday: "long", day: "numeric", month: "long", year: "numeric"
        }).format(new Date());

        return super.render();
    }
}