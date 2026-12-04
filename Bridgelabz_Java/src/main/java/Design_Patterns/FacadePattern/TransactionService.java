package Design_Patterns.FacadePattern;
/*
 * Class: TransactionService
 * Purpose: Performs money transactions.
 */
public class TransactionService {
    public void transferMoney(double amount) {
        System.out.println("Rs. " + amount + " transferred successfully.");
    }
}