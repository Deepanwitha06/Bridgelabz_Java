package Design_Patterns.FacadePattern;
/*
 * Class: AccountService
 * Purpose: Verifies the bank account.
 */
public class AccountService {
    public boolean verifyAccount(int accountNumber) {
        System.out.println("Account verified: " + accountNumber);
        return true;
    }
}