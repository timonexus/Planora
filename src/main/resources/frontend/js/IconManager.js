class IconManager {

    static getIcon(name) {
        return IconManager.icons[name] ?? "";
    }

}

IconManager.icons = {
    home: `<svg viewBox="0 0 24 24"><path d="M3 10.5L12 3l9 7.5"/><path d="M5 9.5V21h14V9.5"/><path d="M9.5 21v-6.5h5V21"/></svg>`,
    calendar: `<svg viewBox="0 0 24 24"><rect x="3" y="5" width="18" height="16" rx="3"/><path d="M16 3v4M8 3v4M3 10h18"/></svg>`,
    duty: `<svg viewBox="0 0 24 24"><rect x="5" y="4" width="14" height="17" rx="3"/><path d="M9 4.5V3h6v1.5"/><path d="M9 13l2 2 4-4.5"/></svg>`,
    teacher: `<svg viewBox="0 0 24 24"><circle cx="9" cy="8" r="3.5"/><path d="M2.5 20c.6-3.4 3.2-5.5 6.5-5.5s5.9 2.1 6.5 5.5"/><path d="M16 4.7a3.5 3.5 0 010 6.6M18.5 14.9c1.7.8 2.7 2.4 3 4.6"/></svg>`,
    badge: `<svg viewBox="0 0 24 24"><circle cx="12" cy="9" r="6"/><path d="M8.7 14.2L7.5 21l4.5-2.6 4.5 2.6-1.2-6.8"/></svg>`,
    plus: `<svg viewBox="0 0 24 24"><path d="M12 5v14M5 12h14"/></svg>`,
    edit: `<svg viewBox="0 0 24 24"><path d="M4 20h4L19 9a2.8 2.8 0 00-4-4L4 16v4z"/><path d="M13.5 6.5l4 4"/></svg>`,
    trash: `<svg viewBox="0 0 24 24"><path d="M4 7h16M9 7V4.5h6V7M6.5 7l.8 12.5h9.4L17.5 7"/><path d="M10 11v5M14 11v5"/></svg>`,
    search: `<svg viewBox="0 0 24 24"><circle cx="11" cy="11" r="6.5"/><path d="M20 20l-4.2-4.2"/></svg>`,
    check: `<svg viewBox="0 0 24 24"><path d="M5 12.5l4.5 4.5L19 7.5"/></svg>`,
    close: `<svg viewBox="0 0 24 24"><path d="M6 6l12 12M18 6L6 18"/></svg>`,
    alert: `<svg viewBox="0 0 24 24"><path d="M12 7v6M12 17h.01"/></svg>`,
    info: `<svg viewBox="0 0 24 24"><path d="M12 11v6M12 7.5h.01"/></svg>`,
    chevronLeft: `<svg viewBox="0 0 24 24"><path d="M14.5 6l-6 6 6 6"/></svg>`,
    chevronRight: `<svg viewBox="0 0 24 24"><path d="M9.5 6l6 6-6 6"/></svg>`,
    clock: `<svg viewBox="0 0 24 24"><circle cx="12" cy="12" r="8.5"/><path d="M12 7.5V12l3 2"/></svg>`
};