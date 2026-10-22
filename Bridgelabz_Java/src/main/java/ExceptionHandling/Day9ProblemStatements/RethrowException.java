package ExceptionHandling.Day9ProblemStatements;
import java.sql.Array;
import java.util.Arrays;
import java.util.List;

class CustomException extends Exception{
    public CustomException(String message){
        super(message);
    }
}
public class RethrowException {
    static List<String> users= Arrays.asList("Alex","Kohn","Tina");
    public static void userTransaction(String username1,String username2) throws CustomException{
        if(!users.contains(username1) || !users.contains(username2)){
            throw new CustomException("one of the user does not exist");
        }
        System.out.println("Transaction successful between "+username1+" and "+username2);
    }

    public static void transaction(String username1,String username2) throws CustomException{
        try{
            userTransaction(username1,username2);
        }catch(CustomException e){
            throw new CustomException("Transaction failed. "+e.getMessage());
        }
    }

    public static void main(String[] args){
        try{
            transaction("Alex","hina");
        }catch(CustomException e){
            System.out.println("Handled in main"+e.getMessage());
        }
    }
}
