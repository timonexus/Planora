function testJavaConnection() {
    const status = document.getElementById("connection-status");

    status.textContent = "Verbindung wird getestet ...";

    window.planoraQuery({
        request: JSON.stringify({
            action: "system.ping",
            data: {}
        }),

        persistent: false,

        onSuccess: function(response) {
            console.log("[Frontend] Raw response:", response);

            try {
                const result = JSON.parse(response);

                console.log("[Frontend] Parsed response:", result);

                if (result.success) {
                    status.textContent = "Java antwortet: " + result.data;
                } else {
                    status.textContent = "Fehler: " + result.error.message;
                }

            } catch (error) {
                console.error("[Frontend] JSON parsing failed:", error);
                status.textContent = "Ungültige Java-Antwort";
            }
        },

        onFailure: function(errorCode, errorMessage) {
            console.error("[Frontend] Request failed:", errorCode, errorMessage);
            status.textContent = "Verbindung fehlgeschlagen";
        }
    });
}