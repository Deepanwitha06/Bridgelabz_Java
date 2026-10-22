package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedException {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        try{
            System.out.println("Enter two numbers: ");
            int a=input.nextInt();
            int b=input.nextInt();
            double result=(double)a/b;
            System.out.println("Result= "+result);
        }catch(ArithmeticException e){
            System.out.println("Any number cannot be divided by 0");
        }catch(InputMismatchException e){
            System.out.println("Enter numeric numbers");
        }finally{
            input.close();
        }
    }
}
