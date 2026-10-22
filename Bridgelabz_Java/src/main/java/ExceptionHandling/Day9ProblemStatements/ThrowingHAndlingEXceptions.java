package ExceptionHandling.Day9ProblemStatements;

import java.io.FileReader;
import java.io.IOException;

public class ThrowingHAndlingEXceptions {

    public static void processDate(String text) throws IOException{
        if(text==null){
            throw new IOException("date cannot be null");
        }
        if(text.isEmpty()){
            throw new IllegalArgumentException("date cannot be empty");
        }
        System.out.println(text);
    }
    public static void main(String[] args){
        try{
            processDate(null);
        }catch (IOException e){
            System.out.println(e.getMessage());
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            processDate("");
        }catch (IOException e){
            System.out.println(e.getMessage());
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            processDate("Hi");
        }catch (IOException e){
            System.out.println(e.getMessage());
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

    }
}
