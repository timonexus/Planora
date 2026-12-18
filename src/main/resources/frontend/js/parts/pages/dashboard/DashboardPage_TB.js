class DashboardPage_TB extends BasePage_TB{
    html = "";

    constructor() {
        super();
        this.buildHTML();
    }

    buildHTML() {
        this.html = `
            <p> Dashboard </p>
        `;
    }

    getHTML(){
        const template = document.createElement("template");

        template.innerHTML = this.html.trim();
        return template.content.firstElementChild;
    }
}