package ExceptionHandling;

import java.util.Scanner;

public class ThrowVsThrows {
    public static double calculateInterest(double amount, double rate, int years) throws IllegalArgumentException{
        if(amount<0 || rate<0){
            throw new IllegalArgumentException("The amount or rate of interest cannot be negative");
        }
        double interest=(amount*rate* years)/100;
        return interest;
    }

    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        try{
            System.out.println("Enter the amount,rate and years: ");
            double amount=input.nextDouble();
            double rate=input.nextDouble();
            int years=input.nextInt();
            System.out.println("Interest: "+calculateInterest(amount,rate,years));
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }finally{
            input.close();
        }
    }
}
