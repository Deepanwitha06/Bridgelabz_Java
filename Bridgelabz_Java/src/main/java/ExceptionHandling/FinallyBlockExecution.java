package ExceptionHandling;

import java.util.Scanner;

public class FinallyBlockExecution {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        try{
            System.out.println("Enter two numbers: ");
            int num1=input.nextInt();
            int num2=input.nextInt();
            int result=num1/num2;
            System.out.println("Result: "+result);
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("Operation completed");
            input.close();
        }

    }
}
