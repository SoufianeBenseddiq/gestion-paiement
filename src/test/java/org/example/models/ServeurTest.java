package org.example.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ServeurTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    private List<Serveur> serveurs;
    private List<Ticket> tickets;
    private SimpleDateFormat sdf;

    @BeforeEach
    void setUp() throws ParseException {
        System.setOut(new PrintStream(outputStream));
        sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Création des promos
        Promo promo1 = new Promo(sdf.parse("01/10/2025"), sdf.parse("31/12/2025"), 10);

        // Création des catégories
        Categorie c1 = new Categorie("CAT1", "Boissons", promo1);
        Categorie c2 = new Categorie("CAT2", "Snacks");

        // Création des produits
        Produit p1 = new Produit("P1", "Café", 10, c1);
        Produit p2 = new Produit("P2", "Chips", 5, c2);

        // Création des serveurs
        Serveur s1 = new Serveur("S1", "Ali", "ali@email.com");
        Serveur s2 = new Serveur("S2", "Sara", "sara@email.com");
        serveurs = Arrays.asList(s1, s2);

        // Création des tickets
        tickets = new ArrayList<>();

        // Ticket 1 : Ali - 10/10/2025
        Ticket t1 = new Ticket(sdf.parse("10/10/2025"), s1);
        ProduitTicket pt1 = new ProduitTicket(p1, t1, 2);
        t1.ajouterProduit(pt1);
        tickets.add(t1);

        // Ticket 2 : Sara - 10/10/2025
        Ticket t2 = new Ticket(sdf.parse("10/10/2025"), s2);
        ProduitTicket pt2 = new ProduitTicket(p2, t2, 3);
        t2.ajouterProduit(pt2);
        tickets.add(t2);

        // Ticket 3 : Ali - 11/10/2025
        Ticket t3 = new Ticket(sdf.parse("11/10/2025"), s1);
        ProduitTicket pt3 = new ProduitTicket(p1, t3, 1);
        t3.ajouterProduit(pt3);
        tickets.add(t3);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // ============================================
    // TESTS POUR rapportQuotidien()
    // ============================================

    @Test
    void testRapportQuotidien_afficheTitre() {
        Serveur.rapportQuotidien(serveurs, tickets);

        String output = outputStream.toString();
        assertTrue(output.contains("==== Rapport quotidien ===="),
                "Le titre du rapport doit être affiché");
    }

    @Test
    void testRapportQuotidien_afficheTousLesJours() {
        Serveur.rapportQuotidien(serveurs, tickets);

        String output = outputStream.toString();

        // Compter le nombre de séparateurs de date
        int countDates = output.split("date :").length - 1;
        assertEquals(2, countDates, "Devrait afficher 2 jours différents (10/10 et 11/10)");
    }

    @Test
    void testRapportQuotidien_afficheTousLesServeurs() {
        Serveur.rapportQuotidien(serveurs, tickets);

        String output = outputStream.toString();

        assertTrue(output.contains("Ali"), "Le serveur Ali doit apparaître");
        assertTrue(output.contains("Sara"), "Le serveur Sara doit apparaître");
    }

    @Test
    void testRapportQuotidien_calculeCorrectementLesRapports() {
        Serveur.rapportQuotidien(serveurs, tickets);

        String output = outputStream.toString();

        // Ali le 10/10: 2 cafés * 10 * 0.9 (promo 10%) = 18 DH
        assertTrue(output.contains("18,00") || output.contains("18.00"),
                "Le rapport d'Ali pour le 10/10 devrait être 18.00 DH");

        // Sara le 10/10: 3 chips * 5 = 15 DH (pas de promo)
        assertTrue(output.contains("15,00") || output.contains("15.00"),
                "Le rapport de Sara pour le 10/10 devrait être 15.00 DH");

        // Ali le 11/10: 1 café * 10 * 0.9 = 9 DH
        assertTrue(output.contains("9,00") || output.contains("9.00"),
                "Le rapport d'Ali pour le 11/10 devrait être 9.00 DH");
    }

    @Test
    void testRapportQuotidien_compteCorrectementLesCommandes() {
        Serveur.rapportQuotidien(serveurs, tickets);

        String output = outputStream.toString();

        // Ali devrait avoir 1 commande le 10/10 et 1 commande le 11/10
        // Sara devrait avoir 1 commande le 10/10
        assertTrue(output.contains("1 commandes"),
                "Le nombre de commandes doit être affiché");
    }

    @Test
    void testRapportQuotidien_avecListeTicketsVide() {
        List<Ticket> ticketsVides = new ArrayList<>();

        Serveur.rapportQuotidien(serveurs, ticketsVides);

        String output = outputStream.toString();
        assertTrue(output.contains("==== Rapport quotidien ===="),
                "Le titre doit s'afficher même sans tickets");
    }

    @Test
    void testRapportQuotidien_serveurSansCommande() throws ParseException {
        // Créer un nouveau serveur sans tickets
        Serveur s3 = new Serveur("S3", "Ahmed", "ahmed@email.com");
        List<Serveur> serveursAvecAhmed = new ArrayList<>(serveurs);
        serveursAvecAhmed.add(s3);

        Serveur.rapportQuotidien(serveursAvecAhmed, tickets);

        String output = outputStream.toString();
        assertTrue(output.contains("Ahmed"), "Ahmed doit apparaître même sans commande");
        // Ahmed devrait avoir 0 commandes et 0.00 de rapport
    }

    // ============================================
    // TESTS POUR rendementServeurs()
    // ============================================

    @Test
    void testRendementServeurs_afficheTitre() {
        Serveur.rendementServeurs(serveurs, tickets);

        String output = outputStream.toString();
        assertTrue(output.contains("==== Classement des serveurs par performance de vente ===="),
                "Le titre du classement doit être affiché");
    }

    @Test
    void testRendementServeurs_afficheTousLesServeurs() {
        Serveur.rendementServeurs(serveurs, tickets);

        String output = outputStream.toString();

        assertTrue(output.contains("Ali"), "Ali doit apparaître dans le classement");
        assertTrue(output.contains("Sara"), "Sara doit apparaître dans le classement");
        assertTrue(output.contains("DH"), "L'unité DH doit être affichée");
    }

    @Test
    void testRendementServeurs_calculeCorrectementLesTotaux() {
        Serveur.rendementServeurs(serveurs, tickets);

        String output = outputStream.toString();

        // Ali total : (2*10*0.9) + (1*10*0.9) = 18 + 9 = 27 DH
        assertTrue(output.contains("27,00") || output.contains("27.00"),
                "Le rendement total d'Ali devrait être 27.00 DH");

        // Sara total : 3*5 = 15 DH
        assertTrue(output.contains("15,00") || output.contains("15.00"),
                "Le rendement total de Sara devrait être 15.00 DH");
    }

    @Test
    void testRendementServeurs_classeParOrdreDecroissant() {
        Serveur.rendementServeurs(serveurs, tickets);

        String output = outputStream.toString();

        // Ali (27 DH) doit apparaître avant Sara (15 DH)
        int indexAli = output.indexOf("Ali");
        int indexSara = output.indexOf("Sara");

        assertTrue(indexAli < indexSara,
                "Ali (meilleur rendement) doit apparaître avant Sara");
    }

    @Test
    void testRendementServeurs_avecListeTicketsVide() {
        List<Ticket> ticketsVides = new ArrayList<>();

        Serveur.rendementServeurs(serveurs, ticketsVides);

        String output = outputStream.toString();

        assertTrue(output.contains("Ali"), "Ali doit apparaître");
        assertTrue(output.contains("Sara"), "Sara doit apparaître");
        assertTrue(output.contains("0,00") || output.contains("0.00"),
                "Les rendements doivent être 0.00 sans tickets");
    }

    @Test
    void testRendementServeurs_avecUnSeulServeur() {
        List<Serveur> unSeulServeur = Arrays.asList(serveurs.get(0));

        Serveur.rendementServeurs(unSeulServeur, tickets);

        String output = outputStream.toString();

        assertTrue(output.contains("Ali"), "Ali doit apparaître");
        assertFalse(output.contains("Sara"), "Sara ne doit pas apparaître");
    }

    @Test
    void testRendementServeurs_avecServeursEgaux() throws ParseException {
        // Créer des tickets pour que Sara ait le même rendement qu'Ali
        Categorie c1 = new Categorie("CAT1", "Test");
        Produit p1 = new Produit("P1", "Test", 27, c1);

        List<Ticket> ticketsEgaux = new ArrayList<>();
        Ticket t1 = new Ticket(sdf.parse("10/10/2025"), serveurs.get(0));
        ProduitTicket pt1 = new ProduitTicket(p1, t1, 1);
        t1.ajouterProduit(pt1);
        ticketsEgaux.add(t1);

        Ticket t2 = new Ticket(sdf.parse("10/10/2025"), serveurs.get(1));
        ProduitTicket pt2 = new ProduitTicket(p1, t2, 1);
        t2.ajouterProduit(pt2);
        ticketsEgaux.add(t2);

        Serveur.rendementServeurs(serveurs, ticketsEgaux);

        String output = outputStream.toString();
        assertTrue(output.contains("27,00") || output.contains("27.00"),
                "Les deux serveurs doivent avoir 27.00 DH");
    }
}
