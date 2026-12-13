package de.timonexus.planora.services.ModelServices;

import java.util.List;
import java.util.Map;

import de.timonexus.planora.models.Themenkategorie;
import de.timonexus.planora.repositories.Repository;
import de.timonexus.planora.repositories.ThemenkategorienRepository;
import de.timonexus.planora.services.bridge.BridgeException;
import de.timonexus.planora.services.interfaces.Service_TB;

public class ThemenkategorieService_TB implements ModelService_TB, Service_TB{

    // attributes
    private final Repository themenkategorieRepository;

    // constructor
    public ThemenkategorieService_TB(){
        this.themenkategorieRepository = new ThemenkategorienRepository();
    }

    public Object save(Map<String, Object> nData) throws Exception {
        String name = this.text(nData, "themenkategorieName");
        if(name.isEmpty()) throw new BridgeException("VALIDATION", "Bitte gib einen Namen ein.");

        int id = this.number(nData, "id", 0);

        int savedId = this.themenkategorieRepository.safe(new Themenkategorie(id, name));

        return idResponse(savedId);
    }

    @Override
    public Object[] loadAll() throws Exception {
        return this.themenkategorieRepository.loadAll();
    }

    public Object delete(Map<String, Object> nData) throws Exception {
        this.themenkategorieRepository.delete(List.of(this.number(nData, "id", 0)));
        return null;
    }
    
}
