package ExceptionHandling;

import java.util.Scanner;

public class MultipleCatchBlocks {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        try{
            System.out.println("Enter no.of elements: ");
            int size=input.nextInt();
            System.out.println("ENter array elements: ");
            int[] num=new int[size];
            for(int i=0;i<size;i++){
                num[i]=input.nextInt();
            }
            System.out.println("ENter the index to retrive: ");
            int index=input.nextInt();
            System.out.println("Element at given index: "+num[index]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid index!");
        }catch(NullPointerException e){
            System.out.println("Array is not initialized!");
        }finally{
            input.close();
        }
    }
}
