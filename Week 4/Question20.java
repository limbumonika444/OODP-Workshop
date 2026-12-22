public class Question20 {
 
    static void methodOne() throws Exception {
 
        try {
            int result = 10 / 0;
 
        } catch (ArithmeticException e) {
            throw new Exception("Error in methodOne", e);
        }
    }
 
    public static void main(String[] args) {
 
        try {
            methodOne();
 
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}