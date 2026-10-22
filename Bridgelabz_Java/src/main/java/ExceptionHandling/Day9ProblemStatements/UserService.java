package ExceptionHandling.Day9ProblemStatements;
import java.util.ArrayList;
import java.util.List;
/*
         Throw and throws
 */

class UserAlreadyExistsException extends Exception{
    public UserAlreadyExistsException(String message){
        super(message);
    }
}
class UserNotFoundException extends Exception{
    public UserNotFoundException(String message){
        super(message);
    }
}

public class UserService {
    static List<String> users=new ArrayList<>();
    public static void registerUser(String username)throws  UserAlreadyExistsException{
        if(users.contains(username)){
            throw new UserAlreadyExistsException("User already exist");
        }
        users.add(username);
        System.out.println("User registered successfully: "+username);
    }

    public static void checkUserExistence(String username)throws UserNotFoundException{
        if(!users.contains(username)){
            throw new UserNotFoundException("User not found");
        }else{
            System.out.println("Found");
        }
    }

    public static void main(String[] args){
        try{
            registerUser("Alex");
            registerUser("Alex");
        }catch (UserAlreadyExistsException e){
            System.out.println(e.getMessage());
        }

        try{
            checkUserExistence("Alex");
            checkUserExistence("John");
        }catch(UserNotFoundException e){
            System.out.println(e.getMessage());
        }
    }
}
