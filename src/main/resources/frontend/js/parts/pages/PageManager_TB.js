class PageManager_TB{

    contentContainer = null;
    pages = [];

    constructor(nContentContainer){
        this.contentContainer = nContentContainer;
        this.pages = new Pages_TB().getPages();

        this.navigateTo("dashboard");
    }


    navigateTo(nPageName){
        const page = this.pages.flatMap(category => category.pages).find(page => page.pageName === nPageName);
        this.contentContainer.replaceChildren();
        this.contentContainer.appendChild(page.page.getHTML());
    }
}