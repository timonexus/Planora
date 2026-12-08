class PageManager{

    constructor(container){
        this.container = container;
        this.pages = new Map();
        this.currentPage = null;
    }

    registerPage(name, page){
        this.pages.set(name, page);
    }

    showPage(name){
        const page = this.pages.get(name);

        console.log("Page-Name:", name);
        console.log("Page-Objekt:", page);
        console.log("Konstruktor:", page?.constructor?.name);
        console.log("Render-Typ:", typeof page?.render);
        console.log("Page-Registry:", this.pages);

        if(!page){
            console.error("Page nicht gefunden: " + name);
            return;
        }

        if(this.currentPage === name){
            return;
        }

        if(this.currentPage !== null){
            this.pages.get(this.currentPage).onLeave();
        }

        this.container.innerHTML = page.render();
        this.container.scrollTop = 0;
        
        this.currentPage = name;

        page.onEnter(this.container);
    }

    reload() {
        const name = this.currentPage;

        if(name === null){
            return;
        }

        this.currentPage = null;
        this.showPage(name);
    }
}