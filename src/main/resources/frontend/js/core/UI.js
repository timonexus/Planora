/* Small helpers shared by all pages: escaping, dates, toasts and modals. */

const Ui = {

    // ------------------------------------------------------------ text
    esc(value) {
        return String(value ?? "")
            .replace(/&/g, "&amp;")
            .replace(/</g, "&lt;")
            .replace(/>/g, "&gt;")
            .replace(/"/g, "&quot;")
            .replace(/'/g, "&#39;");
    },

    plural(count, singular, plural) {
        return count === 1 ? singular : plural;
    },

    // ----------------------------------------------------------- dates
    pad(number) {
        return String(number).padStart(2, "0");
    },

    toIso(date) {
        return `${date.getFullYear()}-${Ui.pad(date.getMonth() + 1)}-${Ui.pad(date.getDate())}`;
    },

    todayIso() {
        return Ui.toIso(new Date());
    },

    parseIso(iso) {
        if (!iso) {
            return null;
        }

        const [year, month, day] = iso.split("-").map(Number);
        return new Date(year, month - 1, day);
    },

    formatDate(iso) {
        const date = Ui.parseIso(iso);

        if (!date) {
            return "Kein Datum";
        }

        return new Intl.DateTimeFormat("de-DE", {
            weekday: "short", day: "2-digit", month: "short", year: "numeric"
        }).format(date);
    },

    formatMonth(date) {
        return new Intl.DateTimeFormat("de-DE", { month: "long", year: "numeric" }).format(date);
    },

    monthShort(date) {
        return new Intl.DateTimeFormat("de-DE", { month: "short" }).format(date).replace(".", "");
    },

    daysBetween(fromIso, toIso) {
        const from = Ui.parseIso(fromIso);
        const to = Ui.parseIso(toIso);
        return Math.round((to - from) / 86400000);
    },

    relativeDay(iso) {
        if (!iso) {
            return "";
        }

        const days = Ui.daysBetween(Ui.todayIso(), iso);

        if (days === 0) return "Heute";
        if (days === 1) return "Morgen";
        if (days === -1) return "Gestern";
        if (days > 1) return `in ${days} Tagen`;

        return `vor ${-days} Tagen`;
    },

    // ---------------------------------------------------------- toasts
    toast(type, message, duration = 3600) {
        const container = document.getElementById("toasts");

        if (!container) {
            return;
        }

        const toast = document.createElement("div");
        toast.className = `toast ${type}`;
        toast.setAttribute("role", type === "error" ? "alert" : "status");

        const icon = type === "success" ? "check" : type === "error" ? "alert" : "info";

        toast.innerHTML = `
            <span class="toast-icon">${IconManager.getIcon(icon)}</span>
            <span>${Ui.esc(message)}</span>
        `;

        container.appendChild(toast);

        const remove = () => {
            toast.classList.add("leaving");
            setTimeout(() => toast.remove(), 220);
        };

        toast.addEventListener("click", remove);
        setTimeout(remove, type === "error" ? duration + 2000 : duration);
    },

    success(message) { Ui.toast("success", message); },
    error(message) { Ui.toast("error", message); },
    info(message) { Ui.toast("info", message); },

    errorMessage(error) {
        return (error && error.message) ? error.message : "Etwas ist schiefgelaufen.";
    }
};

/* ==========================================================================
   Modal
   ========================================================================== */

class Modal {

    /**
     * options: {
     *   title, subtitle, body (html), narrow,
     *   actions: [{ label, kind: "primary"|"ghost"|"danger"|"danger-solid", onClick(modal), left }],
     *   onMount(modal), onClose()
     * }
     */
    static open(options) {
        return new Modal(options);
    }

    static confirm({ title, message, confirmLabel = "Bestätigen", danger = false }) {
        return new Promise(resolve => {
            let result = false;

            Modal.open({
                title,
                subtitle: message,
                narrow: true,
                actions: [
                    { label: "Abbrechen", kind: "ghost", onClick: modal => modal.close() },
                    {
                        label: confirmLabel,
                        kind: danger ? "danger-solid" : "primary",
                        onClick: modal => { result = true; modal.close(); }
                    }
                ],
                onClose: () => resolve(result)
            });
        });
    }

    constructor(options) {
        this.options = options;
        this.closed = false;

        this.backdrop = document.createElement("div");
        this.backdrop.className = "modal-backdrop";

        const actions = (options.actions ?? []).map((action, index) => `
            <button type="button" class="btn btn-${Ui.esc(action.kind ?? "ghost")}" data-action="${index}">
                ${Ui.esc(action.label)}
            </button>
        `);

        const leftActions = (options.actions ?? [])
            .map((action, index) => action.left ? actions[index] : "")
            .join("");

        const rightActions = (options.actions ?? [])
            .map((action, index) => action.left ? "" : actions[index])
            .join("");

        this.backdrop.innerHTML = `
            <div class="modal ${options.narrow ? "narrow" : ""}" role="dialog" aria-modal="true">
                <div class="modal-header">
                    <h3>${Ui.esc(options.title)}</h3>
                    ${options.subtitle ? `<p>${Ui.esc(options.subtitle)}</p>` : ""}
                </div>
                ${options.body ? `<div class="modal-body">${options.body}</div>` : ""}
                <div class="modal-footer">
                    ${leftActions}
                    <span class="grow"></span>
                    ${rightActions}
                </div>
            </div>
        `;

        this.element = this.backdrop.querySelector(".modal");

        this.backdrop.addEventListener("mousedown", event => {
            this.pressedOnBackdrop = event.target === this.backdrop;
        });

        this.backdrop.addEventListener("click", event => {
            if (event.target === this.backdrop && this.pressedOnBackdrop) {
                this.close();
            }
        });

        this.backdrop.querySelectorAll("[data-action]").forEach(button => {
            button.addEventListener("click", () => {
                const action = options.actions[Number(button.dataset.action)];
                action.onClick?.(this);
            });
        });

        this.keyHandler = event => {
            if (event.key === "Escape" && Modal.top === this) {
                this.close();
            }

            if (event.key === "Enter" && Modal.top === this
                    && event.target.tagName === "INPUT" && event.target.type !== "checkbox") {
                const primary = this.backdrop.querySelector(".btn-primary");
                if (primary && !primary.disabled) {
                    event.preventDefault();
                    primary.click();
                }
            }
        };

        document.addEventListener("keydown", this.keyHandler);

        document.body.appendChild(this.backdrop);
        Modal.top = this;

        options.onMount?.(this);

        const firstInput = this.element.querySelector("input:not([type=checkbox]), select, textarea");
        (firstInput ?? this.element.querySelector(".btn-primary, .btn-danger-solid"))?.focus();
    }

    query(selector) {
        return this.element.querySelector(selector);
    }

    queryAll(selector) {
        return [...this.element.querySelectorAll(selector)];
    }

    setBusy(isBusy) {
        this.element.querySelectorAll(".modal-footer .btn").forEach(button => {
            button.disabled = isBusy;
        });
    }

    close() {
        if (this.closed) {
            return;
        }

        this.closed = true;
        document.removeEventListener("keydown", this.keyHandler);

        if (Modal.top === this) {
            Modal.top = null;
        }

        this.backdrop.classList.add("closing");
        setTimeout(() => this.backdrop.remove(), 150);

        this.options.onClose?.();
    }
}

Modal.top = null;
