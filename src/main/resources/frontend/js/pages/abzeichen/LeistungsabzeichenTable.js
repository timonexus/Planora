class LeistungsabzeichenTable extends Table{

    constructor (nContainer, nSelectAllCheckbox){
        super(nContainer, nSelectAllCheckbox);
    }

    async initialize(){
        this.data = await Api.loadAbzeichen();
        this.render();
    }

    render() {
        this.container.innerHTML = "";

        if (this.data.length === 0) {

            this.container.innerHTML = `
                <tr>
                    <td colspan="4" class="table-empty">
                        Keine Abzeichen gefunden.
                    </td>
                </tr>
            `;

            return;
        }

        this.data.forEach(item => {
            const row = document.createElement("tr");

            row.innerHTML = `
                <td class="checkbox-column">
                    <label class="custom-checkbox">
                        <input
                            type="checkbox"
                            class="row-checkbox"
                            value="${item.iD}"
                        >
                        <span class="checkmark"></span>
                    </label>
                </td>
                <td>${item.abzeichenName}</td>
                <td>0</td>
                <td>0</td>  
            `;

            const checkbox = row.querySelector(".row-checkbox");
            checkbox.addEventListener("change", () =>{
                row.classList.toggle("selected", checkbox.checked);
            })

            this.container.appendChild(row);
        })
    }
}