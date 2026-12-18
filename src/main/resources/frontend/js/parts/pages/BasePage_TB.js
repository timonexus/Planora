class BasePage_TB{

    html = "";

    buildHTML() {
        html = ` `;
    }

    getHTML(){
        const template = document.createElement("template");

        template.innerHTML = this.html.trim();
        return template.content.firstElementChild;
    }

}