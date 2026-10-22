package ExceptionHandling.Day9ProblemStatements;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class FileProcessor {
    public static void processFiles(List<String> filePaths){
        for (String filePath:filePaths){
            try (BufferedReader reader=new BufferedReader(new FileReader(filePath))){
                String line;
                while((line= reader.readLine())!=null){
                    System.out.println(line);
                }
            }catch (IOException e){
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args){
        List<String > filePaths=Arrays.asList("ex1.txt","ex2.txt");
        processFiles(filePaths);
    }
}
