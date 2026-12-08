
/* Selectable table with row actions. Renders into a container element. */

class DataTable {

    /**
     * options: {
     *   columns: [{ label, render(item) -> html, className }],
     *   selectable: true,
     *   emptyHtml,
     *   onOpen(item),
     *   onAction(action, item),
     *   onSelectionChange(ids)
     * }
     *
     * Row actions are rendered as buttons with
     * data-action="edit" | "delete".
     */

    constructor(options) {
        this.options = {
            selectable: true,
            ...options
        };

        this.items = [];
        this.selected = new Set();
        this.container = null;
        this.bound = false;
    }

    setItems(items) {
        this.items = Array.isArray(items) ? items : [];

        const ids = new Set(this.items.map(item => item.id));

        for (const id of [...this.selected]) {
            if (!ids.has(id)) {
                this.selected.delete(id);
            }
        }

        this.render();
    }

    selection() {
        return [...this.selected];
    }

    clearSelection() {
        this.selected.clear();
        this.refreshSelection();
    }

    mount(container) {
        this.container = container;

        this.bind();
        this.render();
    }

    render() {
        if (!this.container) {
            return;
        }

        if (this.items.length === 0) {
            this.container.innerHTML = this.options.emptyHtml ?? "";
            this.options.onSelectionChange?.(this.selection());
            return;
        }

        const selectable = this.options.selectable;

        const header = this.options.columns
            .map(column => `
                <th class="${column.className ?? ""}">
                    ${Ui.esc(column.label)}
                </th>
            `)
            .join("");

        const rows = this.items.map(item => {
            const cells = this.options.columns
                .map(column => `
                    <td class="${column.className ?? ""}">
                        ${column.render(item)}
                    </td>
                `)
                .join("");

            return `
                <tr
                    data-id="${Ui.esc(String(item.id))}"
                    class="${this.options.onOpen ? "clickable" : ""}"
                >
                    ${selectable ? `
                        <td class="col-check">
                            <input
                                type="checkbox"
                                class="check"
                                data-role="row"
                                aria-label="Zeile auswählen"
                            >
                        </td>
                    ` : ""}

                    ${cells}

                    <td class="col-actions">
                        <button
                            class="icon-button"
                            data-action="edit"
                            title="Bearbeiten"
                        >
                            ${IconManager.getIcon("edit")}
                        </button>

                        <button
                            class="icon-button danger"
                            data-action="delete"
                            title="Löschen"
                        >
                            ${IconManager.getIcon("trash")}
                        </button>
                    </td>
                </tr>
            `;
        }).join("");

        this.container.innerHTML = `
            <div class="card table-card">
                <table class="table">
                    <thead>
                        <tr>
                            ${selectable ? `
                                <th class="col-check">
                                    <input
                                        type="checkbox"
                                        class="check"
                                        data-role="all"
                                        aria-label="Alle auswählen"
                                    >
                                </th>
                            ` : ""}

                            ${header}

                            <th class="col-actions"></th>
                        </tr>
                    </thead>

                    <tbody>${rows}</tbody>
                </table>
            </div>
        `;

        this.refreshSelection();
    }

    bind() {
        if (this.bound || !this.container) {
            return;
        }

        this.bound = true;

        const find = id =>
            this.items.find(item => String(item.id) === String(id));

        this.container.addEventListener("click", event => {
            const actionButton = event.target.closest("[data-action]");
            const row = event.target.closest("tbody tr");

            if (!row || !this.container.contains(row)) {
                return;
            }

            const item = find(row.dataset.id);

            if (!item) {
                return;
            }

            if (actionButton) {
                event.stopPropagation();

                this.options.onAction?.(
                    actionButton.dataset.action,
                    item
                );

                return;
            }

            if (event.target.closest(".col-check")) {
                return;
            }

            this.options.onOpen?.(item);
        });

        this.container.addEventListener("change", event => {
            const role = event.target.dataset.role;

            if (role === "all") {
                this.selected = event.target.checked
                    ? new Set(this.items.map(item => item.id))
                    : new Set();
            }

            else if (role === "row") {
                const row = event.target.closest("tr");

                if (!row) {
                    return;
                }

                const item = find(row.dataset.id);

                if (!item) {
                    return;
                }

                if (event.target.checked) {
                    this.selected.add(item.id);
                } else {
                    this.selected.delete(item.id);
                }
            }

            else {
                return;
            }

            this.refreshSelection();
        });
    }

    refreshSelection() {
        if (this.container) {
            this.container.querySelectorAll("tbody tr").forEach(row => {
                const isSelected = this.selected.has(
                    this.items.find(item =>
                        String(item.id) === String(row.dataset.id)
                    )?.id
                );

                row.classList.toggle("selected", isSelected);

                const checkbox = row.querySelector('[data-role="row"]');

                if (checkbox) {
                    checkbox.checked = isSelected;
                }
            });

            const all = this.container.querySelector('[data-role="all"]');

            if (all) {
                all.checked =
                    this.items.length > 0 &&
                    this.selected.size === this.items.length;

                all.indeterminate =
                    this.selected.size > 0 &&
                    this.selected.size < this.items.length;
            }
        }

        this.options.onSelectionChange?.(this.selection());
    }
}
