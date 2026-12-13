package de.timonexus.planora.models;

public class Abzeichen implements Model{
    
    // attributes
    private final int id;
    private String abzeichenName;

    // constructor
    public Abzeichen(int nId, String nAbzeichenName){
        this.id = nId;
        this.abzeichenName = nAbzeichenName;
    }


    // getter
    public String getAbzeichenName() {
        return abzeichenName;
    }
    public int getId() {
        return id;
    }

    // setter
    public void setAbzeichenName(String abzeichenName) {
        this.abzeichenName = abzeichenName;
    }
}
