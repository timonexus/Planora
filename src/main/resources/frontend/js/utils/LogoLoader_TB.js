class LogoLoader_TB{

    static path = [
        {version: "version01", path: "../logo/LogoPlanora_[2026-11-13].png", altText: "PlanoraLogo"},
        {version: "version02", path: "../logo/LogoPlanora_[2026-11-15].png", altText: "PlanoraLogo"}
    ]

    static getLogo(nVersion){
        for (const item of this.path) {

            if (item.version.trim() === nVersion.trim()) {
                return `<img src="${item.path}" alt="${item.altText}">`;
            }
        }

        return "";
    }
}