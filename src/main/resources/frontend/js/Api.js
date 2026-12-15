
class Api {

    // ---- Themen
    static loadThemen() {
        return Api.call("themen.loadAll");
    }

    // ---- Abzeichen
    static saveAbzeichen(abzeichen) {
        return Api.call("abzeichen.save", abzeichen);
    }

    static updateAbzeichen(abzeichen) {
        return Api.call("abzeichen.update", abzeichen);
    }

    static loadAbzeichen() {
        return Api.call("abzeichen.loadAll");
    }
    static deleteAbzeichen(nId){
        return Api.call("abzeichen.delete", nId);
    }

    // ---- Themenkategorien
    static loadThemenkategorien() {
        return Api.call("themenkategorien.loadAll")
    }
    static saveThemenkategorien(themenkategorien){
        return Api.call("themenkategorien.save", themenkategorien);
    }
    static updateThemenkategorien(themenkategorien){
        return Api.call("themenkategorien.update", themenkategorien);
    }
    static deleteThemenkategorie(nId){
        return Api.call("themenkategorien.delete", nId);
    }
    static loadKategorie(nId){
        return Api.call("themenkategorie.loadById")
    }

    static call(nAction, nData = {}) {

        return new Promise((resolve, reject) => {

            window.planoraQuery({
                request: JSON.stringify({
                    action: nAction,
                    data: nData
                }),

                persist: false,

                onSuccess(response) {

                    let result;

                    try {
                        result = JSON.parse(response);
                    } catch (error) {
                        reject(new Error("Ungültige Antwort von Java."));
                        return;
                    }

                    if (result.success) {
                        resolve(result.data);
                        return;
                    }

                    const error = new Error(
                        result.error?.message ?? "Unbekannter Fehler."
                    );

                    error.code = result.error?.code;
                    reject(error);
                },

                onFailure(code, message) {
                    reject(
                        new Error(`Verbindung zu Java fehlgeschlagen (${code}: ${message}).`)
                    );
                }
            });
        });
    }
}
