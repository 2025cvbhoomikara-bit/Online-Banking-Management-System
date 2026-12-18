package bankingsystem;

public class BankingSystem {
    public static void main(String[] args) {
        try {
            Bank account = new SavingsAccount(
                "Ananya Sharma", "SB1001", 5000.0, 1000.0
            );

            System.out.println("===== ONLINE BANKING MANAGEMENT SYSTEM =====");
            account.displayDetails();

            System.out.println("\n--- Deposit ---");
            account.deposit(2000.0);

            System.out.println("\n--- Withdrawal ---");
            account.withdraw(3000.0);

            System.out.println("\n--- Updated Account Details ---");
            account.displayDetails();

            System.out.println("\n--- Testing User-Defined Exception ---");
            account.withdraw(5000.0);

        } catch (InsufficientBalanceException e) {
            System.out.println("Banking Error: " + e.getMessage());
        }
    }
}
