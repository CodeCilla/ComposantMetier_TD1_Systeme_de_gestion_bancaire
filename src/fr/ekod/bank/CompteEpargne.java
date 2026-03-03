package fr.ekod.bank;

public class CompteEpargne extends Compte {
    private int plafondDepot; // cts
    private double tauxInteret;

    // Constructeur
    public CompteEpargne(String titulaire, int solde, int plafondDepot, double tauxInteret) {
        super(titulaire, solde, 0);
        this.plafondDepot = plafondDepot;
        this.tauxInteret = tauxInteret;
    }

    // Méthode spécifique au compte Epargne
    public void depotEpargne(int montantCentimes) {
        if (montantCentimes <= 0) {
            System.out.println("Le montant du paiement doit être positif.");
        }
        else if (this.getSolde() + montantCentimes > this.plafondDepot) {
            System.out.println("Dépôt refusé : Le solde total dépasserait le plafond de " + (this.plafondDepot / 100.0) + " €");
        }
        else {
            this.depot(montantCentimes);
        }
    }
    public void calculerInterets() {
        // Calcul des intérêts sur le solde actuel
        // On utilise Math.round pour rester sur un nombre entier de centimes
        int interets = (int) Math.round(this.getSolde() * this.tauxInteret);

        if (interets > 0) {
            this.depot(interets); // On utilise ta méthode depot sécurisée
            System.out.println("Intérêts ajoutés : " + (interets / 100.0) + " €");
        }
    }

    // Getter pour le plafond
    public int getPlafondDepot() {
        return plafondDepot;
    }
}