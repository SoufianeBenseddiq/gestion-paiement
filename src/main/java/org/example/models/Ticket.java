package org.example.models;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Ticket {
    private Date date;
    private double somme;
    private Serveur serveur;
    private ArrayList<ProduitTicket> produitTicketList = new ArrayList<ProduitTicket>();

    public Ticket(Date date, Serveur serveur) {
        this.date = date;
        this.serveur = serveur;
    }

    public void ajouterProduit(ProduitTicket produitTicket) {
        for(ProduitTicket pt : produitTicketList) {
            if(pt.getProduit().getRef().equals(produitTicket.getProduit().getRef())) {
                pt.setQte(pt.getQte() + produitTicket.getQte());
                return;
            }
        }
        this.produitTicketList.add(produitTicket);
    }

    public void calculerTotal(Boolean afficherDetails){
        double remise = 0;
        double somme = 0;
        for(ProduitTicket p : this.produitTicketList){
            Promo promo = p.getProduit().getCategorie().getPromo();
            somme += p.getProduit().getPrix() * p.getQte();
            if (promo != null && promo.getDateFin().after(new Date())) {
                double prc = p.getProduit().getCategorie().getPromo().getPourcentage();
                remise += p.getProduit().getPrix() * p.getQte() * (prc/100);
            }
        }
        double totalAPayer = somme - remise;

        this.somme = totalAPayer;
        if (afficherDetails) {
            DecimalFormat df = new DecimalFormat("0.00");
            System.out.println("\t\t\tMontant sans remise = " + df.format(somme));
            System.out.println("\t\t-------Votre ticket------" );
            System.out.println("\t\t\tRemise = " + df.format(remise));
            System.out.println("\t\t\tTotal à payer = " + df.format(totalAPayer));
        }
    }


    // getters and setters
    public ArrayList<ProduitTicket> getProduitTicketList() {
        return produitTicketList;
    }

    public void setProduitTicket(ArrayList<ProduitTicket> produitTickets) {
        this.produitTicketList = produitTickets;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getSomme() {
        this.calculerTotal(false);
        return somme;
    }

    public void setSomme(double somme) {
        this.somme = somme;
    }

    public Serveur getServeur() {
        return serveur;
    }

    public void setServeur(Serveur serveur) {
        this.serveur = serveur;
    }

}
