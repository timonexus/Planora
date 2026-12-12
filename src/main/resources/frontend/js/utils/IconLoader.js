class IconLoader {

    static getIcons() {
        return [
            {name: "home", html: `<svg viewBox="0 0 24 24"><path d="M3 10.5L12 3l9 7.5"/><path d="M5 9.5V21h14V9.5"/><path d="M9.5 21v-6.5h5V21"/></svg>`},
            {name: "kalendar", html: `<svg viewBox="0 0 24 24"><rect x="3" y="5" width="18" height="16" rx="3"/><path d="M16 3v4M8 3v4M3 10h18"/></svg>`},
            {name: "dienste", html: `<svg viewBox="0 0 24 24"><rect x="5" y="4" width="14" height="17" rx="3"/><path d="M9 4.5V3h6v1.5"/><path d="M9 13l2 2 4-4.5"/></svg>`}
        ] 
    }

    static loadIcon(name) {

        const icons = this.getIcons();

        const icon = icons.find(data => data.name === name);

        if (!icon) {
            console.warn(`[IconLoader] Icon '${name}' nicht gefunden.`);
            return "";
        }
        return icon.html;
    }

}