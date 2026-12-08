class Navigation {
    
    constructor (container, onNavigate){
        this.container = container;
        this.onNavigate = onNavigate;
        this.navigationItems = [];
    }

    initialize(groups){
        this.container.innerHTML = "";
        this.navigationItems = [];

        groups.forEach(group => {
            if(group.pages.length === 0){
                return;
            }

            const groupContainer = document.createElement("div");
            groupContainer.classList.add("navigation-group");

            const groupTitle = document.createElement("div");
            groupTitle.classList.add("navigation-group-title");
            groupTitle.textContent = group.label;

            groupContainer.appendChild(groupTitle);

            group.pages.forEach(entry => {
                const button = document.createElement("button");

                button.classList.add("navigation-item");
                button.dataset.page = entry.name;
                button.title = entry.label;

                button.innerHTML = `
                    <span class="navigation-icon">${IconManager.getIcon(entry.icon)}</span>
                    <span class="navigation-label">${Ui.esc(entry.label)}</span>
                `

                button.addEventListener("click", () => this.onNavigate(entry.name));

                groupContainer.appendChild(button);
                this.navigationItems.push(button)
            });

            this.container.appendChild(groupContainer);
        });
    }

    setActiveItem(pageName){
        this.navigationItems.forEach(item => {
            const isActive = item.dataset.page === pageName;

            item.classList.toggle("active", isActive);

            if(isActive){
                item.setAttribute("aria-current", "page");
            }else{
                item.removeAttribute("aria-current");
            }
        })
    }
}