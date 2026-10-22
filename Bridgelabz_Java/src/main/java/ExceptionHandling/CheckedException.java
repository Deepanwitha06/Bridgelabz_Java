package ExceptionHandling;

import java.io.FileReader;
import java.io.IOException;

public class CheckedException {
    public static void main(String[] args){
        try (FileReader filereader=new FileReader("data.txt")){
            int character;
            while((character=filereader.read())!=-1){
                System.out.println(character);
            }
        }catch(IOException e){
            System.out.println("File not found");
        }
    }
}
