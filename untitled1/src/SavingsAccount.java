public class SavingsAccount extends BankAccount {
    private double interestRate = 0.05;


    public SavingsAccount(String ownerName, double balance, int accountNumber , double interestRate) {
        super(ownerName, balance, accountNumber);
        this.interestRate=interestRate;
    }

    void applyInterest(){
        setBalance(getBalance()+ (getBalance()*interestRate));

    }



}
