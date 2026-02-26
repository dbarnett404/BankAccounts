public class CheckingAccount extends Account {
    private double overdraftLimit; // e.g., 500.00

    public CheckingAccount(String accountNumber, double openingBalance, double overdraftLimit) {
        super(accountNumber, openingBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        if (amount > balance + overdraftLimit) {
            throw new InsufficientFundsException("Withdrawal exceeds overdraft limit.");
        }
        balance -= amount; // deduct amount from balance
    }
    
}
