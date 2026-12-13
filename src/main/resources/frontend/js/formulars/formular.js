class Formular {

    constructor() {
        this.content = null;
    }

    render() {
        throw new Error("render() muss implementiert werden.");
    }

    async save() {
        throw new Error("save() muss implementiert werden.");
    }

    onEnter(container) {
        this.content = container;
    }

    onLeave() {
        this.content = null;
    }

    setBasePage(nBasePage){
        this.basePage = nBasePage;
    }

    setData(){}
}