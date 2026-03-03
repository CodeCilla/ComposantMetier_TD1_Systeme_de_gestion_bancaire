package fr.ekod.bank;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST DU SYSTÈME BANCAIRE EKOD BANK ===\n");

        // --- PARTIE 1 & 2 : COMPTES INDIVIDUELS ---

        Compte compte1 = new Compte("Eric", 10000, 5000);
        Compte compte2 = new Compte("Kenny McCormick");
        CompteCourant ccChef = new CompteCourant("Chef", 20000, 10000, 30000);
        CompteEpargne ceKyle = new CompteEpargne("Kyle Broflovski", 100000, 200000, 0.03);

        compte1.setTitulaire("Eric Cartman");
        compte1.afficherReleve();
        System.out.println(compte1.getTitulaire());
        compte2.setDecouvertAutorise(50000);
        System.out.println("Nouveau découvert de Kenny : " + (compte2.getDecouvertAutorise() / 100.0) + "€");;

        // --- PARTIE 3 : GESTION CENTRALISÉE (BANQUE) ---
        System.out.println("=== TEST DE LA CLASSE BANQUE ===");
        Banque maBanque = new Banque("Ekod Centrale");

        // Ajout des comptes à la banque
        maBanque.ajouterCompte(compte1);
        maBanque.ajouterCompte(ccChef);
        maBanque.ajouterCompte(ceKyle);

        // Test de recherche
        System.out.println("Recherche du compte de Charlie...");
        List<Compte> resultats = maBanque.rechercherParTitulaire("Charlie");
        if (!resultats.isEmpty()) {
            System.out.println("Compte trouvé : " + resultats.getFirst().getNumero());
        }

        // Test de calcul des intérêts globaux
        System.out.print("Application des intérêts mensuels... ");
        double coutPourBanque = maBanque.appliquerInteretsMensuels();
        System.out.println("Coût total pour la banque : " + coutPourBanque + " €");

        // --- PARTIE 4 : TRAÇABILITÉ (OPÉRATIONS) ---
        System.out.println("\n=== TEST DE LA TRAÇABILITÉ (RELEVÉS) ===");

        // Simulations d'opérations sur le compte d'Alice
        compte1.depot(50.0);      // Dépôt
        compte1.retrait(20.0);    // Retrait
        compte1.depot(100.25);    // Dépôt

        // Affichage du relevé détaillé
        compte1.afficherReleve();

        // --- RAPPORT FINAL ---
        maBanque.genererRapport();
    }
}