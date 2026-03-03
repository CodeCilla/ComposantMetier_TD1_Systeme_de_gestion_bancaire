package fr.ekod.bank;

import java.util.ArrayList;
import java.util.List;

public class Compte {
    // --- PROPRIÉTÉS DE BASE ---
    private static int compteur = 10000;
    private final int numero;
    private String titulaire;
    private int solde; // En centimes
    private int decouvertAutorise; // En centimes

    // --- CONSTRUCTEURS ---
    public Compte(String titulaire, int solde, int decouvertAutorise) {
        this.numero = compteur++;
        this.titulaire = titulaire;
        this.solde = solde;
        this.decouvertAutorise = decouvertAutorise;
    }

    public Compte(String titulaire) {
        this(titulaire, 0, 500);
    }

    // =========================================================
    // ### EXERCICES 1 & 2 : OPÉRATIONS DE BASE
    // =========================================================

    // --- DÉPÔTS ---
    public void depot(double montantEuros) {
        int montantCentimes = (int) Math.round(montantEuros * 100);
        this.depot(montantCentimes);
    }

    public void depot(int montant) {
        if (montant > 0) {
            this.solde += montant;
            // Tracé ajouté pour l'Exercice 4
            this.journal.add(new Depot(montant, "Dépôt sur le compte"));
        } else {
            System.out.println("Montant de dépôt invalide");
        }
    }
    // --- RETRAITS ---
    public void retrait(double montantEuros) {
        int montantCentimes = (int) Math.round(montantEuros * 100);
        this.retrait(montantCentimes);
    }

    public void retrait(int montant) {
        if (montant <= 0) {
            System.out.println("La somme retirée doit être supérieure à 0€");
        } else {
            if (this.solde - montant >= -this.decouvertAutorise) {
                this.solde -= montant;
                // Tracé ajouté pour l'Exercice 4
                this.journal.add(new Retrait(montant, "Retrait au guichet/distributeur"));
            } else {
                System.out.println("Retrait refusé : Limite de découvert dépassée");
            }
        }
    }

    // =========================================================
    // ### EXERCICE 4 : TRAÇABILITÉ (ABSTRACTION)
    // =========================================================

    // 2. Journal des opérations
    private final List<Operation> journal = new ArrayList<>();

    // Getter pour permettre à la classe Banque d'ajouter des Virements
    public List<Operation> getJournal() {
        return this.journal;
    }

    // 2. Relevé de compte
    public void afficherReleve() {
        System.out.println("\n********** RELEVÉ DE COMPTE N°" + this.numero + " **********");
        System.out.println("Titulaire : " + this.titulaire);

        if (journal.isEmpty()) {
            System.out.println("Aucune opération enregistrée.");
        } else {
            for (Operation op : journal) {
                // Utilise le polymorphisme sur la méthode afficher() d'Operation
                System.out.println(op.afficher());
            }
        }

        System.out.println("-------------------------------------------");
        System.out.println("Solde final : " + getSoldeEnEuros() + " €");
        System.out.println("*******************************************\n");
    }

    // =========================================================
    // --- ACCESSEURS (GETTERS & SETTERS) ---
    // =========================================================

    public int getNumero() { return numero; }
    public String getTitulaire() { return titulaire; }
    public int getSolde() { return solde; }

    public double getSoldeEnEuros() {
        return (double) this.solde / 100;
    }

    public int getDecouvertAutorise() { return decouvertAutorise; }

    public void setTitulaire(String titulaire) {
        if (titulaire != null && !titulaire.isEmpty()) {
            this.titulaire = titulaire;
        }
    }

    public void setDecouvertAutorise(int decouvertAutorise) {
        if (decouvertAutorise >= 0) {
            this.decouvertAutorise = decouvertAutorise;
        }
    }
}