package org.example.models;

import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.*;

public class Categorie {
    private String ref;
    private String libelle;
    private Promo promo;

    public static void renedementJourDeSemaine(List<Ticket> tickets, List<Categorie> categories) {
        Calendar cal = Calendar.getInstance();
        System.out.println("\n\nRapport pat jour de semaine\n\n");

        for (int day = Calendar.SUNDAY; day <= Calendar.SATURDAY; day++) {

            // initialiser les rendement par categorie pour chaque jour de semaine
            HashMap<String, Double> rendementsCategories = initRendementCategories(categories);

            for (Ticket ticket : tickets) {
                //parcourir les tickets ayant le jour de semaine actuel
                cal.setTime(ticket.getDate());
                int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);

                if (dayOfWeek == day) {
                    for (ProduitTicket produitTicket : ticket.getProduitTicketList()) {
                        //ajouter le prix * qte - remise au rendement total de sa categorie
                        String catRef = produitTicket.getProduit().getCategorie().getRef();

                        double totalProduit = calculerPrixProduitAvecRemise(produitTicket);
                        rendementsCategories.merge(catRef, totalProduit, Double::sum);
                    }
                }
            }

            System.out.println("---- " + getDayName(day) + " ----");
            //obtenir la categorie ayant le rendement maximal
            Map.Entry<String, Double> maxEntry = Collections.max(
                    rendementsCategories.entrySet(),
                    Map.Entry.comparingByValue()
            );
            //obtenir la categorie par ref de la max
            for(Categorie categorie : categories) {
                if(categorie.getRef().equals(maxEntry.getKey())) {
                    System.out.println("La cagtegorie la plus vendue : " + categorie.getLibelle() + " => " + maxEntry.getValue() + " DH");
                }
            }


            System.out.println();
        }
    }

    private static String getDayName(int dayOfWeek) {
        return switch (dayOfWeek) {
            case Calendar.MONDAY -> "Lundi";
            case Calendar.TUESDAY -> "Mardi";
            case Calendar.WEDNESDAY -> "Mercredi";
            case Calendar.THURSDAY -> "Jeudi";
            case Calendar.FRIDAY -> "Vendredi";
            case Calendar.SATURDAY -> "Samedi";
            case Calendar.SUNDAY -> "Dimanche";
            default -> "Inconnu";
        };
    }

    public static double calculerPrixProduitAvecRemise(ProduitTicket p){
        Promo promo = p.getProduit().getCategorie().getPromo();
        double somme = p.getProduit().getPrix() * p.getQte();
        double remise = 0;
        if (promo != null && promo.getDateFin().after(new Date())) {
            double prc = p.getProduit().getCategorie().getPromo().getPourcentage();
            remise = p.getProduit().getPrix() * p.getQte() * (prc/100);
        }
        return (somme - remise);
    }

    public static HashMap<String,Double> initRendementCategories(List <Categorie> categories){
        HashMap<String,Double> listeRendementsDesCategories = new HashMap<>();
        for(Categorie categorie : categories){
            if(!listeRendementsDesCategories.containsKey(categorie.getRef())){
                listeRendementsDesCategories.put(categorie.getRef(),0.0);
            }
        }
        return listeRendementsDesCategories;
    }

    public Categorie(String ref, String libelle) {
        this.ref = ref;
        this.libelle = libelle;
    }
    public Categorie(String ref, String libelle, Promo promo) {
        this.ref = ref;
        this.libelle = libelle;
        this.promo = promo;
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
