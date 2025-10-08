package org.example.models;

public class Categorie {
    private String ref;
    private String libelle;
    private Promo promo;
    public Categorie(String ref, String libelle) {
        this.ref = ref;
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return "Categorie : [ref=" + ref + ", libelle=" + libelle + "]";
    }

    public Promo getPromo() {
        return promo;
    }

    public void setPromo(Promo promo) {
        this.promo = promo;
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}
