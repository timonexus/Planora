class CleanSearchfield {

    constructor(root) {
        this.root = root;
    }

    initialize() {
        const searchfield = this.root.querySelector("#search_inputfield");
        const cleanBtn = this.root.querySelector("#search_iconClose_container");

        if (!searchfield || !cleanBtn) {
            console.error("CleanSearchfield: Elemente nicht gefunden.");
            return;
        }

        cleanBtn.addEventListener("click", () => {
            searchfield.value = "";
        });
    }
}