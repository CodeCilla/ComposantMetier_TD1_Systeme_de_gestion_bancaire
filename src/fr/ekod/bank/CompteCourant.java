package fr.ekod.bank;

public class CompteCourant extends Compte {
    private int plafondPaiement; // En centimes

    // Constructeur
    public CompteCourant(String titulaire, int solde, int decouvert, int plafondPaiement) {
        super(titulaire, solde, decouvert);
        this.plafondPaiement = plafondPaiement;
    }

    // Méthode spécifique au compte courant
    public void payer(int montantCentimes) {
        if (montantCentimes <= 0) {
            System.out.println("Le montant du paiement doit être positif.");
        }
        else if (montantCentimes > this.plafondPaiement) {
            System.out.println("Paiement refusé : Le montant dépasse votre plafond de " + (this.plafondPaiement / 100.0) + " €");
        }
        else {
            this.retrait(montantCentimes);
        }
    }

    // Getter pour le plafond
    public int getPlafondPaiement() {
        return plafondPaiement;
    }
}