/* In-memory stand-in for the Java backend. Only used when the page is opened
   in a normal browser, e.g. for design work. Mirrors the validation of PlanoraApi. */

class MockBackend {

    static ensureData() {
        if (MockBackend.data) {
            return;
        }

        const day = offset => {
            const date = new Date();
            date.setDate(date.getDate() + offset);
            return Ui.toIso(date);
        };

        const ausbilder = ["Anna Becker", "Jonas Weber", "Mara Schulz", "Tim Hoffmann", "Lea Fischer"]
            .map((name, index) => ({ id: index + 1, name }));

        const times = [["16:00", "17:30"], ["16:30", "18:00"], ["17:00", "18:30"]];
        const offsets = [-70, -56, -42, -28, -21, -14, -7, 4, 11, 18, 25];

        const dienste = offsets.map((offset, index) => ({
            id: index + 1,
            date: day(offset),
            dateText: "",
            timeKleine: times[index % 3][0],
            timeGross: times[index % 3][1],
            anwesenheit: ausbilder
                .filter((_, a) => (a + index) % 5 !== 0 && (offset > 0 ? a < 3 : true))
                .map((person, a) => ({
                    ausbilderId: person.id,
                    ausbilderName: person.name,
                    kleine: (a + index) % 3 !== 0,
                    gross: (a + index) % 4 !== 1
                }))
                .filter(entry => entry.kleine || entry.gross)
        }));

        MockBackend.data = {
            ausbilder,
            abzeichen: ["Bronze", "Silber", "Gold"].map((name, index) => ({ id: index + 1, name })),
            dienste,
            nextId: { ausbilder: 6, abzeichen: 4, dienste: dienste.length + 1 }
        };
    }

    static fail(message, code = "VALIDATION") {
        const error = new Error(message);
        error.code = code;
        return error;
    }

    static clone(value) {
        return JSON.parse(JSON.stringify(value));
    }

    static ids(data) {
        const ids = (data.ids ?? []).filter(id => Number(id) > 0);

        if (ids.length === 0) {
            throw MockBackend.fail("Es wurde nichts zum Löschen ausgewählt.");
        }

        return ids;
    }

    static saveName(list, counterKey, data) {
        const name = String(data.name ?? "").trim();

        if (!name) {
            throw MockBackend.fail("Bitte gib einen Namen ein.");
        }

        if (name.length > 80) {
            throw MockBackend.fail("Der Name darf höchstens 80 Zeichen lang sein.");
        }

        if (data.id > 0) {
            const entry = list.find(item => item.id === data.id);

            if (!entry) {
                throw MockBackend.fail("Eintrag existiert nicht.", "DATABASE_ERROR");
            }

            entry.name = name;
            return { id: entry.id };
        }

        const id = MockBackend.data.nextId[counterKey]++;
        list.push({ id, name });

        return { id };
    }

    static async handle(action, data) {
        await new Promise(resolve => setTimeout(resolve, 60));

        MockBackend.ensureData();

        const store = MockBackend.data;
        const byName = (a, b) => a.name.localeCompare(b.name, "de", { sensitivity: "base" });

        switch (action) {

            case "system.ping":
                return "pong";

            case "ausbilder.list":
                return MockBackend.clone([...store.ausbilder].sort(byName));

            case "ausbilder.save":
                return MockBackend.saveName(store.ausbilder, "ausbilder", data);

            case "ausbilder.delete": {
                const ids = MockBackend.ids(data);
                store.ausbilder = store.ausbilder.filter(item => !ids.includes(item.id));
                store.dienste.forEach(dienst => {
                    dienst.anwesenheit = dienst.anwesenheit.filter(entry => !ids.includes(entry.ausbilderId));
                });
                return null;
            }

            case "abzeichen.list":
                return MockBackend.clone([...store.abzeichen].sort(byName));

            case "abzeichen.save":
                return MockBackend.saveName(store.abzeichen, "abzeichen", data);

            case "abzeichen.delete": {
                const ids = MockBackend.ids(data);
                store.abzeichen = store.abzeichen.filter(item => !ids.includes(item.id));
                return null;
            }

            case "dienste.list":
                return MockBackend.clone([...store.dienste].sort((a, b) =>
                    (b.date ?? "").localeCompare(a.date ?? "") || b.id - a.id));

            case "dienste.save": {
                if (!/^\d{4}-\d{2}-\d{2}$/.test(data.date ?? "")) {
                    throw MockBackend.fail("Bitte gib ein gültiges Datum ein.");
                }

                const time = value => {
                    const text = String(value ?? "").trim();

                    if (text === "") return "";
                    if (!/^([01]?\d|2[0-3])[:.][0-5]\d$/.test(text)) return null;

                    const [hours, minutes] = text.split(/[:.]/);
                    return `${hours.padStart(2, "0")}:${minutes}`;
                };

                const timeKleine = time(data.timeKleine);
                const timeGross = time(data.timeGross);

                if (timeKleine === null || timeGross === null) {
                    throw MockBackend.fail("Bitte gib die Uhrzeit im Format HH:MM ein.");
                }

                const anwesenheit = (data.anwesenheit ?? [])
                    .filter(entry => entry.kleine || entry.gross)
                    .map(entry => {
                        const person = store.ausbilder.find(item => item.id === entry.ausbilderId);

                        if (!person) {
                            throw MockBackend.fail("Ausbilder nicht gefunden.", "DATABASE_ERROR");
                        }

                        return {
                            ausbilderId: person.id,
                            ausbilderName: person.name,
                            kleine: !!entry.kleine,
                            gross: !!entry.gross
                        };
                    });

                let dienst = store.dienste.find(item => item.id === data.id);

                if (data.id > 0 && !dienst) {
                    throw MockBackend.fail("Dienst existiert nicht.", "DATABASE_ERROR");
                }

                if (!dienst) {
                    dienst = { id: store.nextId.dienste++ };
                    store.dienste.push(dienst);
                }

                Object.assign(dienst, {
                    date: data.date, dateText: data.date, timeKleine, timeGross, anwesenheit
                });

                return { id: dienst.id };
            }

            case "dienste.delete": {
                const ids = MockBackend.ids(data);
                store.dienste = store.dienste.filter(item => !ids.includes(item.id));
                return null;
            }

            default:
                throw MockBackend.fail(`Unbekannte Aktion: ${action}`, "UNKNOWN_ACTION");
        }
    }
}

MockBackend.data = null;
