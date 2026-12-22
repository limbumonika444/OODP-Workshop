class MyCheckedException extends Exception {
 
    MyCheckedException(String message) {
        super(message);
    }
}
 
public class Question17 {
    public static void main(String[] args) {
 
        // checked exception
        try {
            throw new MyCheckedException("Checked exception");
 
        } catch (MyCheckedException e) {
            System.out.println("Caught: " + e.getMessage());
        }
 
        // unchecked exception
        try {
            throw new IllegalArgumentException("Unchecked exception");
 
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
 