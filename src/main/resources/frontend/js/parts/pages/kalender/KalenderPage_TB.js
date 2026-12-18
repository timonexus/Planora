class KalenderPage_TB extends BasePage_TB{
    html = "";

    constructor() {
        super();
        this.buildHTML();
    }

    buildHTML() {
        this.html = `
            <div class="pageContent" id="pageContent_Kalender">
                <h1> Kalender </h1>
            </div>

        `;
    }

    getHTML(){
        const template = document.createElement("template");

        template.innerHTML = this.html.trim();
        return template.content.firstElementChild;
    }
}