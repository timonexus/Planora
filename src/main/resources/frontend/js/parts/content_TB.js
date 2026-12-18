class Content_TB{

    html = "";

    constructor(){
        this.buildContainer();
    }

    buildContainer(){
        this.html = `
            <div class="contentContainer" id="contentContainer"></div>
        `;
    }

    getHTML() {
        const template = document.createElement("template");

        template.innerHTML = this.html.trim();
        return template.content.firstElementChild;
    }

    onEnter(){
        const contentContainer = document.getElementById("contentContainer");
        this.pageManager = new PageManager_TB(contentContainer);
    }

    getPageManager() {
        return this.pageManager;
    }
}