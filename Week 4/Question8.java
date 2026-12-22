public class Question8 {
    public static void main(String[] args) {
 
        try {
            System.out.println("Outer try block.");
 
            try {
                int result = 10 / 0;
 
            } catch (ArithmeticException e) {
                System.out.println("Inner catch block.");
            }
 
            try {
                int[] numbers = new int[3];
                numbers[5] = 10;
 
            } catch (ArithmeticException e) {
                System.out.println("Inner catch (will not run).");
            }
 
        } catch (Exception e) {
            System.out.println("Outer catch block.");
        }
    }
}