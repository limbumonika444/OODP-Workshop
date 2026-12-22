public class Question1 {
    public static void main(String[] args) {
 
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception: Cannot divide by zero.");
        }
 
        try {
            int[] numbers = new int[Integer.MAX_VALUE];
        } catch (OutOfMemoryError e) {
            System.out.println("Error: Not enough memory.");
        }
    }
}