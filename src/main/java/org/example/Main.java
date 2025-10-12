package org.example;

import org.example.models.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        Promo promo1 = new Promo(sdf.parse("01/10/2025"), sdf.parse("31/10/2025"), 10);
        Promo promo2 = new Promo(sdf.parse("05/10/2025"), sdf.parse("20/10/2025"), 20);

        Categorie c1 = new Categorie("CAT1", "Boissons");
        c1.setPromo(promo1);

        Categorie c2 = new Categorie("CAT2", "Snacks");
        c2.setPromo(promo2);

        Categorie c3 = new Categorie("CAT3", "Desserts");

        List<Categorie> categories = Arrays.asList(c1, c2, c3);

        Produit p1 = new Produit("P1", "Café", 12, c1);
        Produit p2 = new Produit("P2", "Thé", 10, c1);
        Produit p3 = new Produit("P3", "Chips", 3, c2);
        Produit p4 = new Produit("P4", "Sandwich", 15, c2);
        Produit p5 = new Produit("P5", "Gâteau", 20, c3);

        List<Produit> produits = Arrays.asList(p1, p2, p3, p4, p5);

        Serveur s1 = new Serveur("S1", "Ali", "ali@email.com");
        Serveur s2 = new Serveur("S2", "Sara", "sara@email.com");
        List<Serveur> serveurs = Arrays.asList(s1, s2);

        List<Ticket> tickets = new ArrayList<>();

        boolean continuer = true;
        while (continuer) {
            System.out.println("-------------------------------------------------------------");
            System.out.println("\n------------------Créer un nouveau ticket------------------");

            System.out.println("\tChoisir un serveur:");
            for (int i = 0; i < serveurs.size(); i++) {
                System.out.println("\t" + (i + 1) + " - " + serveurs.get(i).getNom());
            }
            int srvChoice = scanner.nextInt();
            scanner.nextLine();
            Serveur serveurChoisi = serveurs.get(srvChoice - 1);

            System.out.print("\tEntrer la date du ticket (format jj/MM/yyyy) : ");
            String dateStr = scanner.nextLine();
            Date dateTicket = sdf.parse(dateStr);
            Ticket ticket = new Ticket(dateTicket, serveurChoisi);

            boolean addProduits = true;
            while (addProduits) {
                System.out.println("\t\tProduits disponibles:");
                for (Produit prod : produits) {
                    System.out.println("\t\t"+prod.getRef() + " - " + prod.getLibelle() + " : " + prod.getPrix() + "DH");
                }

                System.out.print("\t\tEntrer la ref du produit à ajouter (ou 'stop' pour terminer) : ");
                String ref = scanner.nextLine();
                if (ref.equalsIgnoreCase("stop")) {
                    addProduits = false;
                    break;
                }

                Produit selected = null;
                for (Produit prod : produits) {
                    if (prod.getRef().equalsIgnoreCase(ref)) {
                        selected = prod;
                        break;
                    }
                }

                if (selected == null) {
                    System.out.println("\t\tProduit non trouvé.");
                    continue;
                }

                System.out.print("\t\tQuantité : ");
                int qte = scanner.nextInt();
                scanner.nextLine();

                ProduitTicket pt = new ProduitTicket(selected, ticket, qte);
                ticket.ajouterProduit(pt);

                System.out.println("\tProduit ajouté au ticket.");
            }

            tickets.add(ticket);
            ticket.calculerTotal(true);
            System.out.println("Ticket créé ! Total = " + ticket.getSomme());

            System.out.print("Créer un autre ticket ? (oui/non) : ");
            String rep = scanner.nextLine();
            if (!rep.equalsIgnoreCase("oui")) {
                continuer = false;
            }
        }
        //qst 1
        Serveur.rapportQuotidien(serveurs, tickets);
        //qst 2
        Serveur.rendementServeurs(serveurs, tickets);
        //qst 3
        Categorie.renedementJourDeSemaine(tickets, categories);
    }
}
