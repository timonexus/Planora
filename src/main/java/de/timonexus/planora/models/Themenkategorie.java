package de.timonexus.planora.models;

public class Themenkategorie implements Model{

    // attributes
    private final int id;
    private String themenkategorieName;

    // constructor
    public Themenkategorie(int nId, String nThemenkategorieName){
        this.id = nId;
        this.themenkategorieName = nThemenkategorieName;
    }

    // getter
    public int getId() {
        return id;
    }
    public String getThemenkategorieName() {
        return themenkategorieName;
    }

    // setter
    public void setThemenkategorieName(String themenkategorieName) {
        this.themenkategorieName = themenkategorieName;
    }
    
}
