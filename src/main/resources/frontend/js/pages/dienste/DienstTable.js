
class DataTable {

    constructor(container, selectAllCheckbox) {
        this.container = container;
        this.selectAllCheckbox = selectAllCheckbox;
        this.data = [];
    }

    async initialize() {

        this.data = await Api.listDienste();

        console.log("API-Antwort:", this.data);

        this.render();
    }

    render() {

        this.container.innerHTML = "";

        // Select-all-Checkbox erstellen
        this.createHeaderCheckbox();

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

                <td>
                    <div class="date-cell">
                        <span class="date-main">${item.date}</span>
                        <span class="date-relative">
                            ${this.getRelativeDate(item.date)}
                        </span>
                    </div>
                </td>

                <td>
                    <div class="time_ground">
                        <div class="time_ground_svg">
                            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" height="24px" width="24px" fill="#121212"><path d="M15.3,16.7l1.4-1.4L13,11.6V7H11v5.4l4.3,4.3ZM12,22q-2.07,0-3.9-0.79q-1.82-0.79-3.17-2.14Q3.58,17.73 2.79,15.9T2,12Q2,9.92 2.79,8.1Q3.58,6.27 4.93,4.93Q6.28,3.57 8.1,2.79Q9.93,2 12,2t3.9,0.79t3.17,2.14q1.35,1.35 2.14,3.17Q22,9.92 22,12t-0.79,3.9t-2.14,3.17q-1.35,1.35-3.17,2.14T12,22Zm0-10Zm0,8q3.33,0 5.66-2.34T20,12q0-3.33-2.34-5.66T12,4Q8.68,4 6.34,6.34T4,12t2.34,5.66T12,20Z"/></svg>
                        </div>
                        <div class="time_ground_text">
                            <p>${item.uhrzeit_kleine}</p>
                        </div>
                    </div>
                </td>

                <td>
                    <div class="time_ground">
                        <div class="time_ground_svg">
                            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" height="24px" width="24px" fill="#121212"><path d="M15.3,16.7l1.4-1.4L13,11.6V7H11v5.4l4.3,4.3ZM12,22q-2.07,0-3.9-0.79q-1.82-0.79-3.17-2.14Q3.58,17.73 2.79,15.9T2,12Q2,9.92 2.79,8.1Q3.58,6.27 4.93,4.93Q6.28,3.57 8.1,2.79Q9.93,2 12,2t3.9,0.79t3.17,2.14q1.35,1.35 2.14,3.17Q22,9.92 22,12t-0.79,3.9t-2.14,3.17q-1.35,1.35-3.17,2.14T12,22Zm0-10Zm0,8q3.33,0 5.66-2.34T20,12q0-3.33-2.34-5.66T12,4Q8.68,4 6.34,6.34T4,12t2.34,5.66T12,20Z"/></svg>
                        </div>
                        <div class="time_ground_text">
                            <p>${item.uhrzeit_große}</p>
                        </div>
                    </div>
                </td>

                <td>${item.anzahlBetreuer}</td>
            `;

            const checkbox = row.querySelector(".row-checkbox");

            checkbox.addEventListener("change", () => {

                row.classList.toggle("selected", checkbox.checked);

                this.updateHeaderCheckbox();
            });

            this.container.appendChild(row);
        });

        this.updateHeaderCheckbox();
    }

    createHeaderCheckbox() {

        this.selectAllCheckbox.onchange = () => {
            this.handleSelectAll();
        };

    }

    handleSelectAll() {

        const checkboxes = this.container.querySelectorAll(
            ".row-checkbox"
        );

        checkboxes.forEach(checkbox => {

            checkbox.checked = this.selectAllCheckbox.checked;

            const row = checkbox.closest("tr");

            row.classList.toggle("selected", checkbox.checked);
        });

        this.updateHeaderCheckbox();
    }

    updateHeaderCheckbox() {

        const checkboxes = [
            ...this.container.querySelectorAll(".row-checkbox")
        ];

        const checkedCount = checkboxes.filter(
            checkbox => checkbox.checked
        ).length;

        const allChecked =
            checkboxes.length > 0 &&
            checkedCount === checkboxes.length;

        const someChecked =
            checkedCount > 0 && !allChecked;

        this.selectAllCheckbox.checked = allChecked;
        this.selectAllCheckbox.indeterminate = someChecked;
    }

    getRelativeDate(dateValue) {

        const date = this.parseDate(dateValue);

        if (!date) {
            return "";
        }

        const today = new Date();
        today.setHours(0, 0, 0, 0);

        const difference = date.getTime() - today.getTime();

        const days = Math.round(difference / (1000 * 60 * 60 * 24));

        if (days === 0) {
            return "Heute";
        }

        const absoluteDays = Math.abs(days);
        const prefix = days < 0 ? "vor " : "in ";

        if (absoluteDays === 1) {
            return days < 0 ? "Gestern" : "Morgen";
        }

        if (absoluteDays < 7) {
            return `${prefix}${absoluteDays} Tagen`;
        }

        if (absoluteDays < 30) {
            const weeks = Math.round(absoluteDays / 7);

            return `${prefix}${weeks} ${weeks === 1 ? "Woche" : "Wochen"}`;
        }

        if (absoluteDays < 365) {
            const months = Math.round(absoluteDays / 30);

            return `${prefix}${months} ${months === 1 ? "Monat" : "Monaten"}`;
        }

        const years = Math.round(absoluteDays / 365);

        return `${prefix}${years} ${years === 1 ? "Jahr" : "Jahren"}`;
    }


    parseDate(dateValue) {

        if (!dateValue) {
            return null;
        }

        const value = String(dateValue).trim();

        let date;

        // DD.MM.YYYY
        if (/^\d{2}\.\d{2}\.\d{4}$/.test(value)) {

            const [day, month, year] = value.split(".").map(Number);

            date = new Date(year, month - 1, day);

        }

        // YYYY-MM-DD
        else if (/^\d{4}-\d{2}-\d{2}$/.test(value)) {

            const [year, month, day] = value.split("-").map(Number);

            date = new Date(year, month - 1, day);

        }

        else {
            return null;
        }

        // Ungültige Datumsangaben erkennen
        if (
            date.getFullYear() !== Number(
                value.match(/^\d{4}/) ? value.slice(0, 4) : value.slice(6, 10)
            ) ||
            isNaN(date.getTime())
        ) {
            return null;
        }

        date.setHours(0, 0, 0, 0);

        return date;
    }
}
