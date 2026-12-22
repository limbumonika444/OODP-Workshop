public class Question3 {
 
    static void recursive() {
        recursive();
    }
 
    public static void main(String[] args) {
 
        /*
         Object
         
         Throwable
              Error
                   OutOfMemoryError
                   StackOverflowError
           
            Exception
                     IOException (checked)
                     RuntimeException (unchecked)
                         ArithmeticException
                         NullPointerException
                         IndexOutOfBoundsException
                             ArrayIndexOutOfBoundsException
        */
 
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled.");
        }
 
        try {
            String name = null;
            System.out.println(name.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled.");
        }
 
        try {
            recursive();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError caught.");
        }
    }
}
