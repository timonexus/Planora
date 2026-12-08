class BasePage {

    constructor(title, description) {
        this.title = title;
        this.description = description;
        this.root = null;
    }

    // Shell of every page: header (title, description, actions) and a content area.
    render(content = "", actions = "") {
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
        `;
    }

    onEnter(root) {
        this.root = root;
        this.content = root.querySelector("#page-content");
        this.actions = root.querySelector("#page-actions");
    }

    onLeave() {
        this.root = null;
    }

    // false as soon as the user has navigated somewhere else
    alive() {
        return this.root !== null && this.root.isConnected;
    }

    showLoading() {
        this.content.innerHTML = `<div class="loading"><div class="spinner"></div></div>`;
    }

    showError(error) {
        if (!this.alive()) {
            return;
        }

        this.content.innerHTML = `
            <div class="card">
                <div class="empty">
                    <div class="empty-icon">${IconManager.getIcon("alert")}</div>
                    <h3>Daten konnten nicht geladen werden</h3>
                    <p>${Ui.esc(Ui.errorMessage(error))}</p>
                    <button class="btn btn-ghost" data-role="retry">Erneut versuchen</button>
                </div>
            </div>
        `;

        this.content.querySelector('[data-role="retry"]')
            .addEventListener("click", () => this.load());
    }

    async load() {
        // implemented by the pages
    }

}