class AddLeistungsabzeichenFormular extends Formular {

    render() {
        return `
            <div class="formular_base" id="formular_AddLeistungsabzeichen_base">
                <div class="formular_header">
                    <svg viewBox="0 0 24 24"><path d="M12 5v14M5 12h14"/></svg>
                    <h1>Leistungsabzeichen</h1>
                    <span>Hinzufügen eines neuen Leistungsabzeichens</span>
                </div>

                <div class="formular_inputContainer">
                    <div class="formular_inputFieldContainer">
                        <span>Abzeichenname</span>
                        <div class="formular_inputFieldContainer_inputField">
                            <div class="formular_inputFieldContainer_icon">
                                <svg viewBox="0 0 24 24">
                                    <path d="M3 5H13" />
                                    <path d="M8 5V19" />
                            
                                    <path d="M14 10H22" />
                                    <path d="M18 10V19" />
                                </svg>
                            </div>
                            <input type="text" name="formular_inputField" class="formular_inputField" id="formular_inputField_Leistungsabzeichenname" placeholder="z.B. Orange">
                        </div>
                    </div>
                </div>

                <div class="formular_buttons">
                    <div class="formular_button formular_button_abbrechen" data-form-action="close">
                        <span>Abbrechen</span>
                    </div>

                    <div class="formular_button formular_button_speichern" data-form-action="save">
                        <span>Speichern</span>
                    </div>
                </div>
            </div>
        `;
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

        // Hier kommt später dein API-Aufruf hin.
        console.log("[Leistungsabzeichen] Speichern:", name);

        Api.saveAbzeichen({abzeichenName: name});

        return true;
    }
}