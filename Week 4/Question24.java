public class Question24 {
    public static void main(String[] args) {
 
        int[] numbers = {10, 5, 0, 2};
 
        for (int i = 0; i < numbers.length; i++) {
 
            try {
                int result = 100 / numbers[i];
                System.out.println("100 / " + numbers[i] + " = " + result);
 
            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero.");
            }
        }
 
        System.out.println("Program continues normally.");
        System.out.println("Thank you.");
    }
}