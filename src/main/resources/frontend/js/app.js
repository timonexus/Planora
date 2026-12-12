class App{

    constructor() {

        this.pageLoader = new PageLoader();
        this.navigation = new Navigation(this.pageLoader);

    }
}

document.addEventListener("DOMContentLoaded", () => {
    window.app = new App();
});