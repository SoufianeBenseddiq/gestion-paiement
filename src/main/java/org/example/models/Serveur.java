package org.example.models;

import java.text.DecimalFormat;
import java.util.*;

public class Serveur {
    private String matricule;
    private String nom;
    private String email;
    private final static DecimalFormat df = new DecimalFormat("0.00");

    public Serveur(String matricule, String nom, String email) {
        this.matricule = matricule;
        this.nom = nom;
        this.email = email;
    }

//    qst 1 :
    public static void rapportQuotidien(List<Serveur> serveurs, List<Ticket> tickets) {

        System.out.println("\n\n\n");
        System.out.println("==== Rapport quotidien ====");

        List<Date> allDates = new ArrayList<>();
        Calendar cal = Calendar.getInstance();
        for (Ticket t : tickets) {
            cal.setTime(t.getDate());
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);
            allDates.add(cal.getTime());
        }

        Set<Date> uniqueDays = new TreeSet<>(allDates);
        for (Date date : uniqueDays) {
            System.out.println("--------------------------");
            System.out.println("date : " + date);
            System.out.println("--------------------------");
            for (Serveur serveur : serveurs) {
                int nbTickets = 0;
                double rapport = 0;
                for (Ticket ticket : tickets) {
//                    System.out.println("date ticket = " + ticket.getDate());
//                    System.out.println("date comparee = " + date.compareTo(ticket.getDate()));
                    if( isSameDay(ticket.getDate(), date) && serveur.equals(ticket.getServeur()) ){
                        nbTickets++;
                        ticket.calculerTotal(false);
                        rapport += ticket.getSomme();
                    }
                }
                System.out.println("serveur :  " + serveur.getNom() + " | rappport du jour : " + Serveur.df.format(rapport)+ " | pour " + nbTickets + " commandes. " );
            }
        }

    }

//    qst 2 :
    public static void rendementServeurs (List<Serveur> serveurs, List<Ticket> tickets){
        class RendementServeur{
            Serveur serveur;
            double rendement;
            public RendementServeur(Serveur serveur, double rendement) {
                this.serveur = serveur;
                this.rendement = rendement;
            }
        }
        List<RendementServeur> rendements = new ArrayList<RendementServeur>();

        for (Serveur serveur : serveurs) {
            double rendementTotal = 0;
            for (Ticket ticket : tickets) {
                if(ticket.getServeur().equals(serveur)){
                    rendementTotal += ticket.getSomme();
                }
            }
            RendementServeur rendement = new RendementServeur(serveur, rendementTotal);
            rendements.add(rendement);
        }
        rendements.sort((r1,r2)->Double.compare(r2.rendement, r1.rendement));
        System.out.println("\n\n\n");
        System.out.println("==== Classement des serveurs par performance de vente ====");
        for (RendementServeur r : rendements) {
            System.out.println(r.serveur.getNom() + " : " + Serveur.df.format(r.rendement) + " DH");
        }
    }


    @Override
    public boolean equals(Object o) {
        if( !(o instanceof Serveur s)) {
            return false;
        }
        return this.matricule.equals(s.getMatricule());
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    private static boolean isSameDay(Date d1, Date d2) {
        Calendar c1 = Calendar.getInstance();
        Calendar c2 = Calendar.getInstance();
        c1.setTime(d1);
        c2.setTime(d2);
        return c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR)
                && c1.get(Calendar.DAY_OF_YEAR) == c2.get(Calendar.DAY_OF_YEAR);
    }
}
