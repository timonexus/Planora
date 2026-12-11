class Api {

    static isDemo() {
        return typeof window.planoraQuery !== "function";
    }

    static call(action, data = {}) {

console.log("[Api] Demo-Modus:", Api.isDemo());
console.log("[Api] Aktion:", action);

        if (Api.isDemo()) {
            return MockBackend.handle(action, data);
        }

        return new Promise((resolve, reject) => {
            window.planoraQuery({
                request: JSON.stringify({ action, data }),
                persistent: false,

                onSuccess(response) {


    console.log("[Api] Raw response:", response);

    let result;

    try {
        result = JSON.parse(response);
    } catch (error) {
        reject(new Error("Ungültige Antwort von Java."));
        return;
    }

    console.log("[Api] Parsed response:", result);

                    if (result.success) {
                        resolve(result.data);
                        return;
                    }

                    const error = new Error(result.error?.message ?? "Unbekannter Fehler.");
                    error.code = result.error?.code;
                    reject(error);
                },

                onFailure(code, message) {
                    reject(new Error(`Verbindung zu Java fehlgeschlagen (${code}: ${message}).`));
                }
            });
        });
    }

    // ---- Ausbilder
    static listAusbilder() { return Api.call("ausbilder.list"); }
    static saveAusbilder(ausbilder) { return Api.call("ausbilder.save", ausbilder); }
    static deleteAusbilder(ids) { return Api.call("ausbilder.delete", { ids }); }

    // ---- Abzeichen
    static listAbzeichen() { return Api.call("abzeichen.list"); }
    static saveAbzeichen(abzeichen) { return Api.call("abzeichen.save", abzeichen); }
    static deleteAbzeichen(ids) { return Api.call("abzeichen.delete", { ids }); }

    // ---- Dienste
    static listDienste() { return Api.call("dienste.list"); }
    static saveDienst(dienst) { return Api.call("dienste.save", dienst); }
    static deleteDienste(ids) { return Api.call("dienste.delete", { ids }); }
}