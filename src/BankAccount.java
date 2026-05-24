/**
 * Classe de base représentant un compte bancaire générique.
 * Toutes les classes de comptes spécialisés héritent de cette classe.
 */
public class BankAccount {

    // Attributs protégés pour permettre l'accès direct aux classes enfants
    protected String account;
    protected double balance;

    // Constructeur pour initialiser un compte avec un numéro et un solde
    public BankAccount(String account, double balance) {
        this.account = account;
        this.balance = balance;
    }

    // Getters et setters pour lire et modifier les attributs depuis l'extérieur
    public String getAccount() { return account; }
    public void setAccount(String account) { this.account = account; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    // Affichage lisible du compte — utile pour le débogage et le main
    @Override
    public String toString() {
        return "Compte: " + account + " | Solde: " + balance + " FCFA";
    }
}