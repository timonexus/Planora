
class BasePage {

    constructor(title, description = "") {
        this.title = title;
        this.description = description;

        this.content = null;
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
