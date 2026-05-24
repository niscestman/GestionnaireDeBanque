/**
 * Certificat de Dépôt (COD) — hérite de BankAccount.
 * Ajoute une durée en mois pendant laquelle le dépôt est bloqué.
 */
public class COD extends BankAccount {

    // Durée en mois pendant laquelle les fonds sont immobilisés
    private int durationMonths;

    public COD(String account, double balance, int durationMonths) {
        super(account, balance);
        this.durationMonths = durationMonths;
    }

    public int getDurationMonths() { return durationMonths; }
    public void setDurationMonths(int durationMonths) { this.durationMonths = durationMonths; }

    @Override
    public String toString() {
        return "Certificat de Dépôt | " + super.toString() + " | Durée: " + durationMonths + " mois";
    }
}