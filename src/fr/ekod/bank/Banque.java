package fr.ekod.bank;

import java.util.ArrayList;
import java.util.List;

public class Banque {
    private String nom;

    // --- EXERCICE 3 : GESTION CENTRALISÉE ---

    // 1.1 Collection de comptes
    private List<Compte> comptes;

    public Banque(String nom) {
        this.nom = nom;
        this.comptes = new ArrayList<>();
    }

    // 1.2 Recherche multi-critères
    public Compte rechercherCompte(int numero) {
        for (Compte c : comptes) {
            if (c.getNumero() == numero) return c;
        }
        return null;
    }

    public List<Compte> rechercherParTitulaire(String nomTitulaire) {
        List<Compte> resultats = new ArrayList<>();
        for (Compte c : comptes) {
            if (c.getTitulaire().equalsIgnoreCase(nomTitulaire)) {
                resultats.add(c);
            }
        }
        return resultats;
    }

    // 1.3 Statistiques globales
    public double calculerSoldeTotal() {
        int totalCentimes = 0;
        for (Compte c : comptes) {
            totalCentimes += c.getSolde();
        }
        return totalCentimes / 100.0;
    }

    // 2.1 Ajout/suppression de comptes
    public void ajouterCompte(Compte c) {
        this.comptes.add(c);
    }

    public void supprimerCompte(int numero) {
        comptes.removeIf(c -> c.getNumero() == numero);
    }

    // 2.2 Calcul des intérêts mensuels
    public double appliquerInteretsMensuels() {
        int totalInteretsCentimes = 0;
        for (Compte c : comptes) {
            if (c instanceof CompteEpargne) {
                CompteEpargne ce = (CompteEpargne) c;
                int soldeAvant = ce.getSolde();
                ce.calculerInterets();
                totalInteretsCentimes += (ce.getSolde() - soldeAvant);
            }
        }
        return totalInteretsCentimes / 100.0;
    }

    // 2.3 Génération de rapports
    public void genererRapport() {
        System.out.println("\n=== RAPPORT BANQUE : " + nom.toUpperCase() + " ===");
        System.out.println("Nombre de comptes : " + comptes.size());
        for (Compte c : comptes) {
            System.out.println("N°" + c.getNumero() + " | " + c.getTitulaire() + " | Solde: " + c.getSoldeEnEuros() + "€");
        }
        System.out.println("Liquidités totales : " + calculerSoldeTotal() + " €");
        System.out.println("====================================");
    }

    // --- EXERCICE 4 : TRAÇABILITÉ DES OPÉRATIONS ---

    // 2. Développer les classes concrètes : Virement (Logique métier)
    public void effectuerVirement(int numSource, int numDest, int montant, String motif) {
        Compte source = rechercherCompte(numSource);
        Compte dest = rechercherCompte(numDest);

        if (source != null && dest != null && montant > 0) {
            int soldeAvant = source.getSolde();
            source.retrait(montant);

            // Si le retrait a été validé par la classe Compte
            if (source.getSolde() < soldeAvant) {
                dest.depot(montant);

                // Enregistrement de la trace spécifique "Virement" dans les deux journaux
                source.getJournal().add(new Virement(montant, "Virement envoyé à " + dest.getTitulaire() + " : " + motif));
                dest.getJournal().add(new Virement(montant, "Virement reçu de " + source.getTitulaire() + " : " + motif));

                System.out.println("Virement de " + (montant/100.0) + "€ effectué avec succès.");
            }
        } else {
            System.out.println("Virement impossible : comptes introuvables ou montant invalide.");
        }
    }
}