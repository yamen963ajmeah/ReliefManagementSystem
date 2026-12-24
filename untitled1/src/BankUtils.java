import java.util.List;
public class BankUtils {
public static void printAccount(List<? extends BankAccount> accounts){
    for (BankAccount acc: accounts){
        acc.printSummary();
    }

}
public static void addDefaultSavings(List<? super SavingsAccount>list ){
    SavingsAccount defaultAcc = new SavingsAccount("DefaultUser",150.0,9999,0.05);
    list.add(defaultAcc);
}


}
