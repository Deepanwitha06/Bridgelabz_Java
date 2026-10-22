package JavaRegex;
import java.util.Scanner;
import java.util.regex.Pattern;

public class UserRegistration {
    public static boolean validateFirstName(String firstname){
        String regex="[A-Z][a-zA-Z]{2,}";
        return Pattern.matches(regex,firstname);
    }

    public static boolean validateLastName(String lastname){
        String regex="^[A-Z][a-zA-Z]{2,}";
        return Pattern.matches(regex,lastname);
    }

    public static boolean validEmail(String email){
        String regex="^[a-zA-Z0-9]+(\\.[a-zA-Z0-9]+)*@[a-zA-Z]\\.[a-zA-Z]{2,}(\\.[a-zA-z]{2,})?$";
        return Pattern.matches(regex,email);
    }

    public static boolean validMobileNumber(String number){
        String regex="^[0-9]{2} [0-9]{10}";
        return Pattern.matches(regex,number);
    }

    public static boolean validatePassword(String password){
        String regex="(?=.*[A-Z])(?=.*[0-9])(?=(?:[a-zA-Z0-9]*[@$!%?&][A-Za-z0-9]*)$)[A-Za-z0-9!@%&$?]{8,}";
        return Pattern.matches(regex,password);
    }

    public static void main(String[] args){
        Scanner input=new Scanner(System.in);

        System.out.println("ENter firstname,lastname, email, mobile number and password: ");
        String firstName=input.nextLine();
        String lastName=input.nextLine();
        String email=input.nextLine();
        String mobileNumber=input.nextLine();
        String password=input.nextLine();

        System.out.println("First name is "+(validateFirstName(firstName)?"Valid":"Invalid"));
        System.out.println("Last name is "+(validateLastName(lastName)?"Valid":"Invalid"));
        System.out.println("Email is "+(validEmail(email)?"Valid":"Invalid"));
        ;
        System.out.println("mobile numberr is "+(validMobileNumber(mobileNumber)?"Valid":"Invalid"));
        System.out.println("Password is "+(validatePassword(password)?"Valid":"Invalid"));
    }
}
