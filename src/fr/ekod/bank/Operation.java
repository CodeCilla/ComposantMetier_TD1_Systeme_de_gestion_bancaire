package fr.ekod.bank;

import java.time.LocalDateTime;

public abstract class Operation {
    protected LocalDateTime date;
    protected int montant; // En centimes
    protected String description;

    public Operation(int montant, String description) {
        this.date = LocalDateTime.now();
        this.montant = montant;
        this.description = description;
    }

    // Méthode abstraite que chaque type d'opération doit définir
    public abstract String getType();

    public String afficher() {
        return String.format("[%s] %s : %.2f € (%s)",
                getType(), date.toString(), montant / 100.0, description);
    }
}