public class SavingsAccount extends Account {
    private double interestRate; // e.g., 0.05 for 5%

    public SavingsAccount(String accountNumber, double openingBalance, double interestRate) {
        super(accountNumber, openingBalance);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        balance += balance * interestRate; // add interest to balance
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        if (amount > balance) throw new InsufficientFundsException("Insufficient funds for withdrawal.");
        balance -= amount; // deduct amount from balance
    }
    
}
