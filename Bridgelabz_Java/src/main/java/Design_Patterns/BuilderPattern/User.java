package Design_Patterns.BuilderPattern;
/*
 * Class: User
 * Purpose: Represents a user with multiple attributes.
 */

public class User {

    private String name;
    private int age;
    private String email;

    private User(Builder builder) {
        this.name=builder.name;
        this.age=builder.age;
        this.email=builder.email;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
    }
    /*
     * Static Inner Class: Builder
     * Purpose: Builds User objects step by step.
     */

    public static class Builder {

        private String name;
        private int age;
        private String email;

        public Builder setName(String name) {
            this.name=name;
            return this;
        }

        public Builder setAge(int age) {
            this.age=age;
            return this;
        }

        public Builder setEmail(String email) {
            this.email=email;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}