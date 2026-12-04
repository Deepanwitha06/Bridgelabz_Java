package Design_Patterns.FacadePattern;
/*
 * Class: BankFacade
 * Purpose: Provides a simplified interface to bank services.
 */
public class BankFacade {
    private AccountService accountService;
    private BalanceService balanceService;
    private TransactionService transactionService;

    public BankFacade() {
        accountService=new AccountService();
        balanceService=new BalanceService();
        transactionService=new TransactionService();
    }

    public void checkBalance(int accountNumber) {
        if(accountService.verifyAccount(accountNumber)) {
            balanceService.checkBalance();
        }
    }

    public void transferMoney(int accountNumber,double amount) {
        if(accountService.verifyAccount(accountNumber)) {
            transactionService.transferMoney(amount);
        }
    }
}