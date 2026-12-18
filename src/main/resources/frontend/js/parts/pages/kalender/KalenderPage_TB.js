class KalenderPage_TB extends BasePage_TB{
    html = "";

    constructor() {
        super();
        this.buildHTML();
    }

    buildHTML() {
        this.html = `
            <p> Kalender </p>
        `;
    }

    getHTML(){
        const template = document.createElement("template");

        template.innerHTML = this.html.trim();
        return template.content.firstElementChild;
    }
}