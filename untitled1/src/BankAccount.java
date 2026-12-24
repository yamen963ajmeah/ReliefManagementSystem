

public class BankAccount implements Printable{
    private String ownerName ;
    private int accountNumber;
    private double balance ;

    public BankAccount(String ownerName, double balance, int accountNumber) {
        this.ownerName = ownerName;
        this.balance = balance;
        this.accountNumber = accountNumber;
        if(balance<0){
            balance=0;
        }
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int  accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {                           //*
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    void deposit(double amount){                             //*
        if (amount>0){
            System.out.println("you deposit your amount :" + amount + "to your account");
        balance+=amount;
        }
    }

    void withdraw(double amount){                         //*
        if(amount>0 && balance >=amount){
            balance-=amount;
            System.out.println("you withdraw amount :" + amount );
        }
        else {
            System.out.println("you can't withdraw your amount sir ");
        }
    }

@Override
public void printSummary(){
    System.out.println("Account #" + getAccountNumber() + "| Owner : " + getOwnerName() + "|Balance : " + getBalance());
    }

}
