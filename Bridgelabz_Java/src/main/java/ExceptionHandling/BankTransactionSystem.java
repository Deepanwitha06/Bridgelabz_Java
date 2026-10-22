package ExceptionHandling;

import java.util.Scanner;

class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String message){
        super(message);
    }
}

public class BankTransactionSystem {
    public static void withdraw(double amount,double balance) throws InsufficientBalanceException,IllegalArgumentException{
        if(amount<0) {
            throw new IllegalArgumentException("Invalid amount!");
        }
        if(amount>balance){
            throw new InsufficientBalanceException("Insufficient balance!");
        }
    }

    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        try{
            System.out.println("Enter balance and withdraw amount: ");
            double balance=input.nextDouble();
            double amount=input.nextDouble();
            withdraw(amount,balance);
            balance=balance-amount;
            System.out.println("Withdrawal successful, new balance: "+balance);
        }catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }finally{
            input.close();
        }
    }
}
