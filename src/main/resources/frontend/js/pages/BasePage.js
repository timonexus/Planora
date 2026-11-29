class BasePage {

    constructor(title, description) {
        this.title = title;
        this.description = description;
    }

    render(content) {
        return `
            <div class="page">
                <header class="page-header">
                    <div>
                        <h2>${this.title}</h2>
                        <p>${this.description}</p>
                    </div>
                </header>

                <section class="page-content">
                    ${content}
                </section>
            </div>
        `;
    }

    onEnter() {
        // Wird aufgerufen, wenn die Page geöffnet wird.
    }

    onLeave() {
        // Wird aufgerufen, wenn die Page verlassen wird.
    }

}