package org.example.models;

import java.util.ArrayList;
import java.util.Date;

public class Panier {
    private int id;
    private Date date;
    private static int defaultId = 0;
    private ArrayList<Produit> produits = new ArrayList<Produit>();

    @Override
    public String toString() {
        return "Panier [id=" + id + ", date=" + date + "]";
    }

    public Panier(Date date) {
        this.id = ++defaultId;
        this.date = date;
    }

    private double calculerRemise(){
        double remise = 0;
        for(Produit p : produits){
            Promo promo = p.getCategorie().getPromo();
            if (promo != null) {
                if(promo.getDateFin().after(this.date)){
                    double prc = p.getCategorie().getPromo().getPourcentage();
                    remise += p.getPrix() * (prc/100);
                }
            }
        }
        return remise;
    }

    public double calculerTotalAvecRemise(){
        double total = 0;
        for(Produit p : produits){
            total += p.getPrix();
        }
        double remise = this.calculerRemise();
        System.out.println("total sans remise = " + total);
        System.out.println("remise = " + remise);
        double totalAvecRemise = total - remise;
        System.out.println("total avec remise = " + totalAvecRemise);
        return totalAvecRemise;
    }

    public ArrayList<Produit> getProduits() {
        return produits;
    }

    public void setProduits(ArrayList<Produit> produits) {
        this.produits = produits;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
