public class PaymentAccount {
 
    private double balance;
 
    public PaymentAccount(double balance) {
        this.balance = balance;
    }
 
    public double getBalance() {
        return balance;
    }
 
   
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
          
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            double shortfall = amount - balance;
            throw new InsufficientFundsException(
                "Cannot withdraw " + amount + " from a balance of " + balance,
                shortfall
            );
        }
        balance -= amount;
    }
}
