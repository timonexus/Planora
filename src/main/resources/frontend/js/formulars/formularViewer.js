
class FormularViewer {

    constructor(container) {
        this.container = container;
        this.formulare = new Map();
        this.currentFormular = null;

        this.initializeEventListeners();
    }

    register(name, formular) {

        if (this.formulare.has(name)) {
            throw new Error(
                `[FormularViewer] Formular '${name}' existiert bereits.`
            );
        }

        this.formulare.set(name, formular);
    }

    open(name, nBasePage, data = null) {

        const formular = this.formulare.get(name);

        if (!formular) {
            console.warn(
                `[FormularViewer] Formular '${name}' nicht gefunden.`
            );
            return;
        }

        this.close();

        formular.setBasePage(nBasePage);

        // Bei JEDEM Öffnen Daten überschreiben
        formular.setData(data);

        this.currentFormular = formular;

        this.container.innerHTML = formular.render();
        this.container.hidden = false;

        const formularElement =
            this.container.querySelector(".formular_base");

        if (!formularElement) {
            console.error("[FormularViewer] Formular-Element fehlt.");
            return;
        }

        formular.onEnter(formularElement);
    }

    async save() {

        if (!this.currentFormular) return;

        try {

            const saved = await this.currentFormular.save();

            if (saved !== false) {
                this.close();
            }

        } catch (error) {
            console.error(
                "[FormularViewer] Fehler beim Speichern:",
                error
            );
        }
    }

    close() {

        if (!this.currentFormular) return;

        this.currentFormular.onLeave();

        this.currentFormular = null;

        this.container.innerHTML = "";
        this.container.hidden = true;
    }

    initializeEventListeners() {

        this.container.addEventListener("click", event => {

            const button = event.target.closest("[data-form-action]");

            if (button && this.container.contains(button)) {

                const action = button.dataset.formAction;

                if (action === "save") {
                    this.save();
                }

                if (action === "close") {
                    this.close();
                }

                return;
            }

            if (event.target === this.container) {
                this.close();
            }
        });
    }
}
