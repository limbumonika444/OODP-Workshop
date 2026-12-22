public class Question16 {
 
    static void checkNumber() {
 
        try {
            int result = 10 / 0;
 
        } catch (ArithmeticException e) {
            System.out.println("Exception caught in checkNumber.");
            throw e;
        }
    }
 
    public static void main(String[] args) {
 
        try {
            checkNumber();
 
        } catch (ArithmeticException e) {
            System.out.println("Exception handled in main.");
            System.out.println("Message: " + e.getMessage());
        }
    }
}