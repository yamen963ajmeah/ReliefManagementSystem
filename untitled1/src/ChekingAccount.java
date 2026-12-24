
public class ChekingAccount extends BankAccount {
    private double transactionFee;

    public ChekingAccount(String ownerName, double balance, int accountNumber, double transactionFee) {
        super(ownerName, balance, accountNumber);
        this.transactionFee = transactionFee;
    }

    @Override
    void withdraw(double amount) {
        double totalAmount = amount + transactionFee;
        if (amount <= 0) {
            System.out.println(" the amount must be bigger than 0");
            return;
        }
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount);
        } else {
            System.out.println("your balance is not enough ");
        }
    }

}
