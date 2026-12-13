
class BasePage {

    constructor(title, description = "") {
        this.title = title;
        this.description = description;

        this.content = null;

        this.selectedIds = new Set();
    }

    render() {
        return "";
    }

    onEnter(container) {
        this.content = container;
    }

    onLeave() {
        this.content = null;
    }

}
