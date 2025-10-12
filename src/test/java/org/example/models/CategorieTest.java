package org.example.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class CategorieTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    private List<Ticket> tickets;
    private List<Categorie> categories;
    private SimpleDateFormat sdf;

    @BeforeEach
    void setUp() throws ParseException {
        System.setOut(new PrintStream(outputStream));
        sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Création des promos
        Promo promo1 = new Promo(sdf.parse("01/10/2025"), sdf.parse("31/12/2025"), 15);

        // Création des catégories
        Categorie c1 = new Categorie("CAT1", "Boissons", promo1);
        Categorie c2 = new Categorie("CAT2", "Snacks");
        Categorie c3 = new Categorie("CAT3", "Desserts");
        categories = Arrays.asList(c1, c2, c3);

        // Création des produits
        Produit p1 = new Produit("P1", "Café", 20, c1);
        Produit p2 = new Produit("P2", "Chips", 10, c2);
        Produit p3 = new Produit("P3", "Gâteau", 30, c3);

        // Création des serveurs
        Serveur s1 = new Serveur("S1", "Ali", "ali@email.com");

        tickets = new ArrayList<>();

        // Lundi 13/10/2025 - Boissons dominantes
        Ticket t1 = new Ticket(sdf.parse("13/10/2025"), s1);
        ProduitTicket pt1 = new ProduitTicket(p1, t1, 5);
        t1.ajouterProduit(pt1);
        tickets.add(t1);

        // Mardi 14/10/2025 - Snacks dominants
        Ticket t2 = new Ticket(sdf.parse("14/10/2025"), s1);
        ProduitTicket pt2 = new ProduitTicket(p2, t2, 8);
        t2.ajouterProduit(pt2);
        tickets.add(t2);

        // Mercredi 15/10/2025 - Desserts dominants
        Ticket t3 = new Ticket(sdf.parse("15/10/2025"), s1);
        ProduitTicket pt3 = new ProduitTicket(p3, t3, 4);
        t3.ajouterProduit(pt3);
        tickets.add(t3);

        // Dimanche 12/10/2025 - Boissons
        Ticket t4 = new Ticket(sdf.parse("12/10/2025"), s1);
        ProduitTicket pt4 = new ProduitTicket(p1, t4, 3);
        t4.ajouterProduit(pt4);
        tickets.add(t4);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testRendementJourDeSemaine_displaysAllDays() {
        Categorie.renedementJourDeSemaine(tickets, categories);

        String output = outputStream.toString();

        // Vérifier que tous les jours de la semaine sont affichés
        assertTrue(output.contains("Dimanche"));
        assertTrue(output.contains("Lundi"));
        assertTrue(output.contains("Mardi"));
        assertTrue(output.contains("Mercredi"));
        assertTrue(output.contains("Jeudi"));
        assertTrue(output.contains("Vendredi"));
        assertTrue(output.contains("Samedi"));
    }

    @Test
    void testRendementJourDeSemaine_showsCorrectCategories() {
        Categorie.renedementJourDeSemaine(tickets, categories);

        String output = outputStream.toString();

        // Vérifier que les catégories apparaissent
        assertTrue(output.contains("Boissons") || output.contains("Snacks") || output.contains("Desserts"));
        assertTrue(output.contains("La cagtegorie la plus vendue"));
    }

    @Test
    void testRendementJourDeSemaine_calculatesWithPromo() {
        Categorie.renedementJourDeSemaine(tickets, categories);

        String output = outputStream.toString();

        // Dimanche : 3 cafés * 20 * 0.85 (15% promo) = 51 DH
        // Lundi : 5 cafés * 20 * 0.85 = 85 DH
        assertTrue(output.contains("51.0") || output.contains("85.0"));
    }

    @Test
    void testRendementJourDeSemaine_withEmptyTickets() {
        List<Ticket> emptyTickets = new ArrayList<>();

        Categorie.renedementJourDeSemaine(emptyTickets, categories);

        String output = outputStream.toString();

        // Tous les jours doivent être affichés même sans tickets
        assertTrue(output.contains("Lundi"));
        assertTrue(output.contains("Mardi"));
    }

    @Test
    void testRendementJourDeSemaine_withMultipleTicketsSameDay() throws ParseException {
        // Ajouter plusieurs tickets pour le même jour
        Serveur s2 = new Serveur("S2", "Sara", "sara@email.com");

        Produit p1 = new Produit("P1", "Café", 20, categories.get(0));
        Produit p2 = new Produit("P2", "Chips", 10, categories.get(1));

        Ticket t5 = new Ticket(sdf.parse("13/10/2025"), s2);
        ProduitTicket pt5 = new ProduitTicket(p1, t5, 2);
        t5.ajouterProduit(pt5);
        tickets.add(t5);

        Ticket t6 = new Ticket(sdf.parse("13/10/2025"), s2);
        ProduitTicket pt6 = new ProduitTicket(p2, t6, 10);
        t6.ajouterProduit(pt6);
        tickets.add(t6);

        Categorie.renedementJourDeSemaine(tickets, categories);

        String output = outputStream.toString();

        // Le lundi devrait avoir le cumul des ventes
        assertTrue(output.contains("Lundi"));
    }

    @Test
    void testCalculerPrixProduitAvecRemise_withPromo() throws ParseException {
        Promo promo = new Promo(sdf.parse("01/10/2025"), sdf.parse("31/12/2025"), 20);
        Categorie cat = new Categorie("CAT1", "Test", promo);
        Produit prod = new Produit("P1", "TestProduit", 100, cat);
        Ticket ticket = new Ticket(new Date(), new Serveur("S1", "Test", "test@test.com"));
        ProduitTicket pt = new ProduitTicket(prod, ticket, 2);

        double result = Categorie.calculerPrixProduitAvecRemise(pt);

        // 2 * 100 * 0.8 (20% promo) = 160
        assertEquals(160.0, result, 0.01);
    }

    @Test
    void testCalculerPrixProduitAvecRemise_withoutPromo() {
        Categorie cat = new Categorie("CAT1", "Test");
        Produit prod = new Produit("P1", "TestProduit", 50, cat);
        Ticket ticket = new Ticket(new Date(), new Serveur("S1", "Test", "test@test.com"));
        ProduitTicket pt = new ProduitTicket(prod, ticket, 3);

        double result = Categorie.calculerPrixProduitAvecRemise(pt);

        // 3 * 50 = 150
        assertEquals(150.0, result, 0.01);
    }

    @Test
    void testInitRendementCategories_createsMapForAllCategories() {
        HashMap<String, Double> result = Categorie.initRendementCategories(categories);

        assertEquals(3, result.size());
        assertTrue(result.containsKey("CAT1"));
        assertTrue(result.containsKey("CAT2"));
        assertTrue(result.containsKey("CAT3"));

        // Tous les rendements doivent être initialisés à 0.0
        assertEquals(0.0, result.get("CAT1"));
        assertEquals(0.0, result.get("CAT2"));
        assertEquals(0.0, result.get("CAT3"));
    }

    @Test
    void testInitRendementCategories_withEmptyList() {
        List<Categorie> emptyCategories = new ArrayList<>();
        HashMap<String, Double> result = Categorie.initRendementCategories(emptyCategories);

        assertTrue(result.isEmpty());
    }
}
