class App_TB{
    
    sidebar = null;
    appContainer = null;

    constructor () {
        this.appContainer = document.getElementById("appContainer");

        this.sidebar = new Sidebar_TB("1.0.0-SNAPSHOT", LogoLoader_TB.getLogo("version02"));
        this.content = new Content_TB();
    }

    addParts(){
        this.appContainer.appendChild(this.sidebar.getHTML());
        this.appContainer.appendChild(this.content.getHTML());
        this.content.onEnter();
        this.sidebar.onEnter(this.content.getPageManager());
    }
}

const app = new App_TB();
app.addParts();