package Design_Patterns.FacadePattern;
/*
 * Class: Main
 * Purpose: Demonstrates the Facade Pattern.
 */
public class Main {
    public static void main(String[] args) {

        BankFacade bank=new BankFacade();

        bank.checkBalance(101);

        bank.transferMoney(101,2000);
    }
}
