import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[]args){
        SavingsAccount saveings = new SavingsAccount("omar",200,5023,0.09);
        ChekingAccount chekings = new ChekingAccount("Sara",300,5024,3);
        saveings.deposit(200);
        saveings.applyInterest();
        chekings.withdraw(50.0);
        Printable[] account = {saveings,chekings};
        for (Printable acc :account){
            acc.printSummary();}


        AccountBox<SavingsAccount> savingsBox = new AccountBox<>();
        SavingsAccount acc1 = new SavingsAccount("Yamen",100.0,5021,0.05);


        List<SavingsAccount> savingsList= new ArrayList<>();
        savingsList.add(acc1);

        List<ChekingAccount> chekingList=new ArrayList<>();
        ChekingAccount acc2 = new ChekingAccount("sara",80.0,5022,5);
       chekingList.add(acc2);
        System.out.println("---Savings Accounts---");
       BankUtils.printAccount(savingsList);

        System.out.println("---Chaking Accounts---");
        BankUtils.printAccount(chekingList);

        BankUtils.addDefaultSavings(savingsList);
        System.out.println("---Savings Accounts---");
        BankUtils.printAccount(savingsList);




    }
}