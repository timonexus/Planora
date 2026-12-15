class ThemenPageTable_TB{

    // attributes
    tableContainer = null;
    data = {};

    constructor(nTableContainer) {
        this.tableContainer = nTableContainer;
    }

    fillTable(nFilter){
        this.loadData();

        const filteredData = this.data.filter(item => (item.themenName ?? "").toLowerCase().includes(nFilter.toLowerCase()));

        filteredData.forEach(item => {
            const row = document.createElement("tr");

            // checkbox
            const checkbox = document.createElement("td");
            checkbox.innerHTML = `
                <label class="custom-checkbox">
                    <input
                        type="checkbox"
                        class="row-checkbox"
                        value="${item.id}"
                        checked}
                    >
                    <span class="checkmark"></span>
                </label>
            `;

            // themeName
            const themenName = document.createElement("td");
            themenName.textContent = item.themenName ?? "";

            // kategorie
            const kategorieName = document.createElement("td");
            kategorieName.textContent = Api.loadKategorie(item.kategorieId).kategorieName;

            // leistungsabzeichen
            const abzeichenName = document.createElement("td");
        });
    }

    loadData() {
        this.data = Api.loadThemen();
    }
}