class MyInvalidAgeException extends Exception {
 
    MyInvalidAgeException(String message) {
        super(message);
    }
}
 
class InvalidMarksException extends Exception {
 
    InvalidMarksException(String message) {
        super(message);
    }
}
 
public class Question23 {
 
    static void checkAge(int age) throws MyInvalidAgeException {
        if (age < 18) {
            throw new MyInvalidAgeException("Invalid age.");
        }
        System.out.println("Age is valid.");
    }
 
    static void checkMarks(int marks) throws InvalidMarksException {
        if (marks > 100 || marks < 0) {
            throw new InvalidMarksException("Invalid marks.");
        }
        System.out.println("Marks are valid.");
    }
 
    public static void main(String[] args) {
 
        try {
            checkAge(16);
 
        } catch (MyInvalidAgeException e) {
            System.out.println(e.getMessage());
        }
 
        try {
            checkMarks(120);
 
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}