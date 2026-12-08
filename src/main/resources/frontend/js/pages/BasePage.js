class BasePage{

    constructor(title, description){
        this.title = title;
        this.description = description;
        this.root = null;
    }

    render(content = "", actions = ""){
        return `
            <div class="page">
                <header class="page-header">
                    <div>
                        <h2>${Ui.esc(this.title)}</h2>
                        <p id="page-description">${Ui.esc(this.description)}</p>
                    </div>
                    <div class="page-actions" id="page-actions">${actions}</div>
                </header>

                <section class="page-content" id="page-content">
                    ${content}
                </section>
            </div>
        `
    }

    onEnter(root) {
        this.root = root;
        this.content = root.querySelector("#page-content");
        this.actions = root.querySelector("#page-actions");
    }

    onLeave() {
        this.root = null;
    }
}