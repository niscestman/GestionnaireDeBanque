/**
 * Compte courant — hérite de BankAccount.
 * Ajoute un attribut limit (plafond de découvert autorisé).
 */
public class CheckingAccount extends BankAccount {

    // Limite de découvert propre au compte courant
    private double limit;

    public CheckingAccount(String account, double balance, double limit) {
        // On délègue l'initialisation des attributs communs à la classe parent
        super(account, balance);
        this.limit = limit;
    }

    public double getLimit() { return limit; }
    public void setLimit(double limit) { this.limit = limit; }

    @Override
    public String toString() {
        return "Compte Courant | " + super.toString() + " | Limite: " + limit + " FCFA";
    }
}