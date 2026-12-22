public class Question14 {
    public static void main(String[] args) {
 
        for (int i = 1; i <= 2; i++) {
 
            try {
                if (i == 1) {
                    int a = 10 / 0;
                } else {
                    String text = null;
                    text.length();
                }
 
            } catch (ArithmeticException | NullPointerException e) {
                System.out.println("An exception occurred: " + e.getClass().getSimpleName());
            }
        }
    }
}
 