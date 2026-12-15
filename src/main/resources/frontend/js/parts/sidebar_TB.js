class Sidebar_TB{

    html = "";
    version = "";
    logo = "";

    constructor(nVersion, nLogo) {
        this.version = nVersion;
        this.logo = nLogo;

        this.buildSidebar();
    }

    buildSidebar() {
        this.html = `
            <aside class="sidebar" id="sidebar">
                <div class="sidebar_base" id="sidebar_base">
                    <div class="sidebar_header" id="sidebar_header">
                        <div class="sidebar_header_logo" id="sidebar_header_logo">
                            ${this.logo}
                        </div>
                        <div class="sidebar_header_textContainer" id="sidebar_header_textContainer">
                            <p class="sidebar_header_title" id="sidebar_header_title">Planora</p>
                            <p class="sidebar_header_description" id="sidebar_header_description">Your place to plan</p>
                        </div>
                    </div>

                    <div class="sidebar_navigationContainer" id="sidebar_navigationContainer">
                        <div class="sidebar_navigationGroup" id="sidebar_navigationGroup">
                            <p class="sidebar_navigationGroup_title" id="sidebar_navigationGroup_title">ÜBERSICHT</p>
                            <div class="sidebar_navigationElement">
                                <div class="sidebar_navigationElement_icon"></div>
                                <div class="sidebar_navigationElement_text">
                                    <p>Dashboard</p>
                                </div>
                            </div>
                            <div class="sidebar_navigationElement">
                                <div class="sidebar_navigationElement_icon"></div>
                                <div class="sidebar_navigationElement_text">
                                    <p>Kalendar</p>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="sidebar_footer" id="sidebar_footer">
                        <div class="sidebar_footer_version" id="sidebar_footer_version">
                            <p>${this.version}</p>
                        </div>
                    </div>
                </div>
            </aside>
        `;
    }

    getHTML(){
        const template = document.createElement("template");

        template.innerHTML = this.html.trim();
        return template.content.firstElementChild;
    }
}