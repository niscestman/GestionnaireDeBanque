/**
 * Classe principale de l'application BankManager.
 * Crée une instance de chaque type de compte et affiche leurs informations.
 */
public class BankManager {

    public static void main(String[] args) {

        // Création d'un compte courant avec une limite de découvert de 500 000 FCFA
        CheckingAccount checking = new CheckingAccount("CC-001", 150000, 500000);

        // Création d'un compte d'épargne avec un taux d'intérêt de 3.5%
        SavingsAccount savings = new SavingsAccount("CE-002", 800000, 3.5);

        // Création d'un certificat de dépôt bloqué pendant 12 mois
        COD cod = new COD("COD-003", 2000000, 12);

        System.out.println("=== BANK MANAGER ===\n");

        // Affichage des 3 comptes — chaque toString() est surchargé dans les classes enfants
        System.out.println(checking);
        System.out.println(savings);
        System.out.println(cod);

        System.out.println("\n--- Modification des attributs ---");

        // Modification des attributs account et balance via les setters hérités
        checking.setAccount("CC-001-UPDATED");
        checking.setBalance(200000);

        // Lecture des attributs via les getters hérités de BankAccount
        System.out.println("Nouveau numéro : " + checking.getAccount());
        System.out.println("Nouveau solde  : " + checking.getBalance() + " FCFA");

        System.out.println("\n====================");
    }
}