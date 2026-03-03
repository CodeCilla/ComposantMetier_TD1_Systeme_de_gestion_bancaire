package fr.ekod.bank;

public class Retrait extends Operation {
    public Retrait(int montant, String description) {
        super(montant, description);
    }

    @Override
    public String getType() {
        return "RETRAIT";
    }
}