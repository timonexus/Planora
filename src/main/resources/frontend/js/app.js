class App{

    constructor() {

        this.pageLoader = new PageLoader();
        this.navigation = new Navigation(this.pageLoader);

        this.formularViewer = new FormularViewer(
            document.getElementById("formular_background")
        );

        this.formularViewer.register(
            "addLeistungsabzeichen",
            new AddLeistungsabzeichenFormular()
        );

        this.formularViewer.register("addThemenkategorie", new AddThemenkategorieFormular());

    }
}

document.addEventListener("DOMContentLoaded", () => {
    window.app = new App();
});