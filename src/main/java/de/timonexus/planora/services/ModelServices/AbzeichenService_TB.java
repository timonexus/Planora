package de.timonexus.planora.services.ModelServices;

import java.util.List;
import java.util.Map;

import de.timonexus.planora.models.Abzeichen;
import de.timonexus.planora.repositories.AbzeichenRepository;
import de.timonexus.planora.repositories.Repository;
import de.timonexus.planora.services.bridge.BridgeException;
import de.timonexus.planora.services.interfaces.Service_TB;

public class AbzeichenService_TB implements ModelService_TB, Service_TB{

    // attributes
    private final Repository abzeichenRepository;

    // constructor
    public AbzeichenService_TB(){
        this.abzeichenRepository = new AbzeichenRepository();
    }

    public Object save(Map<String, Object> nData) throws Exception {
        String name = this.text(nData, "abzeichenName");
        if(name.isEmpty()) throw new BridgeException("VALIDATION", "Bitte gib einen Namen ein.");

        int id = this.number(nData, "id", 0);

        int savedId = this.abzeichenRepository.safe(new Abzeichen(id, name));

        return idResponse(savedId);
    }

    public Object[] loadAll() throws Exception {
        return this.abzeichenRepository.loadAll();
    }

    public Object delete(Map<String, Object> nData) throws Exception {
        this.abzeichenRepository.delete(List.of(this.number(nData, "id", 0)));
        return null;
    }
    
}
