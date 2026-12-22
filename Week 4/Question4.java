public class Question4 {
    public static void main(String[] args) {
 
        for (int i = 1; i <= 3; i++) {
 
            try {
                if (i == 1) {
                    int a = 10 / 0;
                } else if (i == 2) {
                    int[] numbers = {10, 20, 30};
                    System.out.println(numbers[5]);
                } else {
                    String name = null;
                    System.out.println(name.length());
                }
 
            } catch (ArithmeticException e) {
                System.out.println("Arithmetic Exception occurred.");
 
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid array index.");
 
            } catch (NullPointerException e) {
                System.out.println("Null value error.");
            }
        }
    }
    
}
