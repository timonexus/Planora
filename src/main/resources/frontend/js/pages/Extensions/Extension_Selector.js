class Selector {

    constructor(root, ids, defaultId) {
        this.root = root;
        this.ids = ids;
        this.defaultId = defaultId;

        this.options = [];
    }

    initialize() {
        this.options = this.ids.map(id => ({
            element: this.root.querySelector(`#${id}`),
            active: id === this.defaultId
        }));

        this.bind();
        this.display();
    }

    bind() {
        this.options.forEach(option => {
            option.element.addEventListener("click", () => {
                this.select(option);
            });
        });
    }

    select(selectedOption) {
        this.options.forEach(option => {
            option.active = option === selectedOption;
        });

        this.display();
    }

    display() {
        this.options.forEach(option => {
            option.element.classList.toggle("active", option.active);
        });
    }
}