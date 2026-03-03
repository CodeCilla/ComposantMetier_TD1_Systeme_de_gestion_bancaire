package fr.ekod.bank;

public class Depot extends Operation {
    public Depot(int montant, String description) {
        super(montant, description); // Envoie les infos à la classe mère Operation
    }

    @Override
    public String getType() {
        return "DÉPÔT";
    }
}