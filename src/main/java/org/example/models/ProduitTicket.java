package org.example.models;

public class ProduitTicket {
    private int id;
    private static int id_gen = 1;
    private Produit produit;
    private Ticket ticket;
    private int qte;

    public ProduitTicket(Produit produit, Ticket ticket, int qte) {
        this.produit = produit;
        this.ticket = ticket;
        this.qte = qte;
        this.id = id_gen++;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public int getQte() {
        return qte;
    }

    public void setQte(int qte) {
        this.qte = qte;
    }
}
