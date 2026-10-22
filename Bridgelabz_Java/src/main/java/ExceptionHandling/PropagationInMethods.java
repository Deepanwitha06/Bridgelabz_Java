package ExceptionHandling;

import java.util.Scanner;

public class PropagationInMethods {
    public static void method1() throws ArithmeticException{
        int reult=10/0;
    }

    public static void method2(){
        method1();
    }

    public static void main(String[] args){
        try{
            method2();
        }catch (ArithmeticException e){
            System.out.println("Handled exception in main");
        }
    }
}
