
class IconLoader {

    static getIcons() {
        return [

            // Startseite
            {
                name: "home",
                html: `
                    <svg viewBox="0 0 24 24">
                        <path d="M3 10.5L12 3l9 7.5"/>
                        <path d="M5 9.5V21h14V9.5"/>
                        <path d="M9.5 21v-6.5h5V21"/>
                    </svg>
                `
            },

            // Kalender
            {
                name: "kalendar",
                html: `
                    <svg viewBox="0 0 24 24">
                        <rect x="3" y="5" width="18" height="16" rx="2.5"/>
                        <path d="M16 3v4M8 3v4"/>
                        <path d="M3 10h18"/>
                        <path d="M8 14h.01M12 14h.01M16 14h.01"/>
                        <path d="M8 17h.01M12 17h.01"/>
                    </svg>
                `
            },

            // Dienste
            {
                name: "dienste",
                html: `
                    <svg viewBox="0 0 24 24">
                        <rect x="5" y="4" width="14" height="17" rx="2.5"/>
                        <path d="M9 4V3h6v1"/>
                        <path d="M8.5 12.5l2.5 2.5 4.5-5"/>
                        <path d="M8.5 17h7"/>
                    </svg>
                `
            },

            // Ausbildung
            {
                name: "ausbildung",
                html: `
                    <svg viewBox="0 0 24 24">
                        <rect x="3" y="5" width="18" height="14" rx="2"/>
                        <path d="M3 9h18"/>
                        <path d="M8 5V3M16 5V3"/>
                        <circle cx="12" cy="14" r="2.5"/>
                        <path d="M10.5 16l-1 4 2.5-1.5 2.5 1.5-1-4"/>
                    </svg>
                `
            },

            // Leistungsabzeichen
            {
                name: "leistungsabzeichen",
                html: `
                    <svg viewBox="0 0 24 24">
                        <path d="M12 3l2.7 2.1 3.4.1.1 3.4L20.5 12l-2.3 2.7-.1 3.4-3.4.1L12 20.5l-2.7-2.3-3.4-.1-.1-3.4L3.5 12l2.3-2.7.1-3.4 3.4-.1L12 3z"/>
                        <path d="M12 8l1.2 2.5 2.8.4-2 2 .5 2.8-2.5-1.3-2.5 1.3.5-2.8-2-2 2.8-.4L12 8z"/>
                    </svg>
                `
            },

            {
                name: "themenkategorien",
                html: `
                    <svg viewBox="0 0 24 24">
                        <path d="M12 3.5L16.5 11H7.5L12 3.5Z"/>
                        <path d="M17 13.5A3.5 3.5 0 1 1 10 13.5A3.5 3.5 0 0 1 17 13.5Z"/>
                        <path d="M4.5 13H8.5V19H4.5Z"/>
                    </svg>
                `
            },

            {
                name: "themen",
                html: `
                    <svg viewBox="0 0 24 24">
                        <path d="M4.5 6.5H10L12 8.5H19.5V18A1.5 1.5 0 0 1 18 19.5H5A1.5 1.5 0 0 1 3.5 18V7.5A1 1 0 0 1 4.5 6.5Z"/>
                        <path d="M7 12H16"/>
                        <path d="M7 15H13"/>
                    </svg>
                `
            }

        ];
    }

    static loadIcon(name) {

        const icon = this.getIcons().find(data => data.name === name);

        if (!icon) {
            console.warn(`[IconLoader] Icon '${name}' nicht gefunden.`);
            return "";
        }

        return icon.html;
    }

}
