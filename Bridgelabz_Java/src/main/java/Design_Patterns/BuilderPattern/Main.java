package Design_Patterns.BuilderPattern;
/*
 * Class: Main
 * Purpose: Demonstrates Builder Pattern.
 */

public class Main {
    public static void main(String[] args) {
        User user = new User.Builder()
                .setName("Deepanwitha")
                .setAge(22)
                .setEmail("deepanwitha@gmail.com")
                .build();

        user.display();
    }
}