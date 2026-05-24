/**
 * Compte d'épargne — hérite de BankAccount.
 * Ajoute un taux d'intérêt annuel propre à ce type de compte.
 */
public class SavingsAccount extends BankAccount {

    // Taux d'intérêt annuel appliqué au solde de l'épargne
    private double interestRate;

    public SavingsAccount(String account, double balance, double interestRate) {
        super(account, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    @Override
    public String toString() {
        return "Compte Épargne | " + super.toString() + " | Taux: " + interestRate + "%";
    }
}