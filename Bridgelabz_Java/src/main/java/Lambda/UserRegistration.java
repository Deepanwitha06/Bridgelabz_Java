package Lambda;
import java.util.Scanner;

interface Validator{
    boolean validate(String input);
}

public class UserRegistration {
    public static void main(String[] args){
        //scanner variable
        Scanner input=new Scanner(System.in);

        //first name validation
        System.out.println("Enter the first name: ");
        String name=input.nextLine();
        Validator firstName=nameInput->nameInput!=null && (nameInput.matches("^[A-Z][a-zA-Z]{2,}$"));
        if(firstName.validate(name)) {
            System.out.println("Valid first name");
        } else {
            System.out.println("Invalid first name");
        }

        //last name validation
        System.out.println("Enter last name: ");
        String name2=input.nextLine();
        Validator lastName=nameInput->nameInput!=null && (nameInput.matches("^[A-Z][a-zA-Z]{2,}$"));
        if(lastName.validate(name)) {
            System.out.println("Valid last name");
        } else {
            System.out.println("Invalid last name");
        }

        //mail validation
        System.out.println("Enter the mail: ");
        String inputMail=input.nextLine();
        Validator email=nameInput->nameInput!=null && (nameInput.matches("^[a-zA-Z0-9]+(\\.[a-zA-Z0-9]+)?@[a-zA-Z0-9]+\\.[a-zA-Z0-9]{2,}(\\.[a-zA-Z]{2,})?$"));
        if(email.validate(inputMail)){
            System.out.println("Valid email");
        } else {
            System.out.println("Invalid email");
        }

        //mobile number validation
        System.out.println("Enter the mobile number: ");
        String number=input.nextLine();
        Validator mobileNumber=nameInput->nameInput!=null && (nameInput.matches("^[0-9]{2} [0-9]{10}$"));
        if(mobileNumber.validate(number)){
            System.out.println("Valid mobile number");
        } else {
            System.out.println("Invalid mobile number");
        }


        // Password Validation
        System.out.println("Enter the password: ");
        String password=input.nextLine();
        Validator passwordValidator=passwordInput-> passwordInput!=null &&
                        passwordInput.length()>=8 &&
                        passwordInput.matches(".*[A-Z].*") &&
                        passwordInput.matches(".*[0-9].*") &&
                        passwordInput.matches(".*[^a-zA-Z0-9].*") &&
                        passwordInput.replaceAll("[a-zA-Z0-9]","").length()==1;

        if(passwordValidator.validate(password)){
            System.out.println("Valid password");
        } else {
            System.out.println("Invalid password");
        }

        input.close();
    }
}
