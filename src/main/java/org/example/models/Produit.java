package org.example.models;

public class Produit {
    private String ref;
    private String libelle;
    private double prix;
    private Categorie categorie;

    @Override
    public String toString() {
        return "Produit : ref=" + ref + ", libelle=" + libelle + ", prix=" + prix;
    }

    @Override
    public boolean equals(Object obj) {
        if(!(obj instanceof Produit produit)) {
            return false;
        }
        return (this.ref.equals(produit.ref)
                && this.libelle.equals(produit.libelle)
                && this.prix == produit.prix);
    }

    public Produit(String ref, String libelle, double prix, Categorie categorie) {
        this.ref = ref;
        this.libelle = libelle;
        this.prix = prix;
        this.categorie = categorie;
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

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

}
