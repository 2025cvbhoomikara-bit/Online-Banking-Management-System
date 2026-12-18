package bankingsystem;

public class SavingsAccount extends Account {
    private double minimumBalance;

    public SavingsAccount(String name, String accountNumber,
                          double initialBalance, double minimumBalance) {
        super(name, accountNumber, initialBalance);
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        System.out.println("Savings Account Withdrawal Request: Rs. " + amount);
        if (amount > getBalance()) {
            throw new InsufficientBalanceException(
                "Insufficient balance! Available balance: Rs. " + getBalance()
            );
        }
        if (amount > 0 && getBalance() - amount < minimumBalance) {
            throw new InsufficientBalanceException(
                "Withdrawal denied! Minimum balance of Rs. "
                + minimumBalance + " must be maintained."
            );
        }
        super.withdraw(amount);
    }
}
