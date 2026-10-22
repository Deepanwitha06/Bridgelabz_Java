package ExceptionHandling;

import java.util.Scanner;

public class NestedTryCatch {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        try{
            System.out.println("Enter the size:");
            int size=input.nextInt();
            System.out.println("Enter the elements: ");
            int[] num=new int[size];
            for(int i=0;i<size;i++){
                num[i]=input.nextInt();
            }
            System.out.println("ENter the index and divisor: ");
            int index=input.nextInt();
            int divisor=input.nextInt();
            try{
                System.out.println("Element at given index: "+num[index]);
                int result=num[index]/divisor;
                System.out.println("result: "+result);
            }catch (ArrayIndexOutOfBoundsException e){
                System.out.println("Invalid array index!");
            }catch (ArithmeticException e){
                System.out.println("Cannot divide by zero!");
            }
        }finally {
            input.close();
        }
    }
}
