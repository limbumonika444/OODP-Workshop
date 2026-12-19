
final class Name3 {

    private final String firstName;
    private final String lastName;

    public Name3(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}

public class Question3Demo {

    public static void main(String[] args) {

        Name3 n1 = new Name3("Ram", "Sharma");

        System.out.println("First Name: " + n1.getFirstName());
        System.out.println("Last Name: " + n1.getLastName());
    }
}
