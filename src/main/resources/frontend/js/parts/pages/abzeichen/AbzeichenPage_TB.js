class AbzeichenPage_TB extends BasePage_TB {
    html = "";

    constructor() {
        super();
        this.buildHTML();
    }

    buildHTML() {
        this.html = `
            <div class="defaultPage">
                <div class="pageHeader">
                    <div class="pageHeader_headline">
                        <div class="pageHeader_headline_title">
                            <h1>Leistungsabzeichen</h1>
                        </div>
                        <div class="pageHeader_toolbox_searchGround">
                            <div class="pageHeader_toolbox_searchbar_icon">
                                <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" height="24px" width="24px" fill="#121212"><path d="M19.6,21l-6.3-6.3q-0.75,0.6-1.72,0.95T9.5,16q-2.72,0-4.61-1.89Q3,12.23 3,9.5Q3,6.77 4.89,4.89T9.5,3t4.61,1.89T16,9.5q0,1.1-0.35,2.07T14.7,13.3L21,19.6L19.6,21ZM9.5,14q1.88,0 3.19-1.31T14,9.5T12.69,6.31T9.5,5T6.31,6.31T5,9.5t1.31,3.19T9.5,14Z"/></svg>
                            </div>
                            <input type="text" name="pageHeader_toolbox_searchbar_input" id="pageHeader_toolbox_searchbar_input" placeholder="Suchen">
                        </div>
                        <div class="pageHeader_headline_actionButton">
                            <div class="pageHeader_headline_actionButton_icon">
                                <svg viewBox="0 0 24 24">
                                    <path d="M12 5v14M5 12h14"/>
                                </svg>
                            </div>
                            <p>Neues Leistungsabzeichen</p>
                        </div>
                    </div>
                </div>
            </div>
        `;
    }

    getHTML(){
        const template = document.createElement("template");

        template.innerHTML = this.html.trim();
        return template.content.firstElementChild;
    }
}