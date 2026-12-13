
class AddLeistungsabzeichenFormular extends Formular {

    constructor() {
        super();

        this.id = null;
        this.abzeichenName = "";
    }

    render() {

        const isEdit = this.id !== null;

        return `
            <div class="formular_base" id="formular_AddLeistungsabzeichen_base">

                <div class="formular_header">

                    <svg viewBox="0 0 24 24">
                        ${
                            isEdit
                                ? '<path d="M12 20h9"/><path d="M16.5 3.5a2.12 2.12 0 0 1 3 3L8 18l-4 1 1-4Z"/>'
                                : '<path d="M12 5v14"/><path d="M5 12h14"/>'
                        }
                    </svg>

                    <h1>Leistungsabzeichen</h1>

                    <span>
                        ${isEdit
                            ? "Bearbeiten eines Leistungsabzeichens"
                            : "Hinzufügen eines neuen Leistungsabzeichens"}
                    </span>

                </div>

                <div class="formular_inputContainer">

                    <div class="formular_inputFieldContainer">

                        <span>Abzeichenname</span>

                        <div class="formular_inputFieldContainer_inputField">

                            <div class="formular_inputFieldContainer_icon">
                                <svg viewBox="0 0 24 24">
                                    <path d="M3 5H13"/>
                                    <path d="M8 5V19"/>
                                    <path d="M14 10H22"/>
                                    <path d="M18 10V19"/>
                                </svg>
                            </div>

                            <input
                                type="text"
                                name="formular_inputField"
                                class="formular_inputField"
                                id="formular_inputField_Leistungsabzeichenname"
                                placeholder="z.B. Orange"
                            >

                        </div>
                    </div>
                </div>

                <div class="formular_buttons">

                    <div class="formular_button formular_button_abbrechen"
                         data-form-action="close">
                        <span>Abbrechen</span>
                    </div>

                    <div class="formular_button formular_button_speichern"
                         data-form-action="save">
                        <span>${isEdit ? "Änderungen speichern" : "Speichern"}</span>
                    </div>

                </div>

            </div>
        `;
    }

    onEnter(container) {

        super.onEnter(container);

        const input = this.content.querySelector(
            "#formular_inputField_Leistungsabzeichenname"
        );

        input.value = this.abzeichenName;
        input.focus();
    }

    setData(data = null) {

        this.id = data?.id ?? null;
        this.abzeichenName = data?.abzeichenName ?? "";

    }

    async save() {

        const input = this.content.querySelector(
            "#formular_inputField_Leistungsabzeichenname"
        );

        const name = input.value.trim();

        if (!name) {
            input.focus();
            return false;
        }

        try {

            if (this.id !== null) {

                await Api.updateAbzeichen({
                    id: this.id,
                    abzeichenName: name
                });

            } else {

                await Api.saveAbzeichen({
                    abzeichenName: name
                });

            }

            // Tabelle über erfolgreiche Änderung informieren
            window.dispatchEvent(
                new CustomEvent("planora:abzeichen-saved")
            );

            return true;

        } catch (error) {

            console.error(
                "[AddLeistungsabzeichenFormular] Speichern fehlgeschlagen:",
                error
            );

            return false;
        }
    }
}
