public class Question12 {
 
    static int checkNumber() {
 
        try {
            System.out.println("Inside try block.");
            return 10;
 
        } catch (Exception e) {
            System.out.println("Inside catch block.");
            return 0;
 
        } finally {
            System.out.println("Finally block executed.");
        }
    }
 
    static int divide(int a, int b) {
 
        try {
            return a / b;
 
        } catch (ArithmeticException e) {
            System.out.println("Inside catch block.");
            return 0;
 
        } finally {
            System.out.println("Finally block executed.");
        }
    }
 
    public static void main(String[] args) {
 
        int result = checkNumber();
        System.out.println("Returned value: " + result);
 
        int result2 = divide(10, 0);
        System.out.println("Returned value: " + result2);
    }
}