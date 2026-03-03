package fr.ekod.bank;

public class Virement extends Operation {
    public Virement(int montant, String description) {
        super(montant, description);
    }

    @Override
    public String getType() {
        return "VIREMENT";
    }
}