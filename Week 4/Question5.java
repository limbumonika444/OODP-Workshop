import java.io.FileReader;
import java.io.IOException;

public class Question5 {
    public static void main(String[] args) {
 
        // Checked Exception
        try {
            FileReader file = new FileReader("data.txt");
            System.out.println("File opened.");
            file.close();
 
        } catch (IOException e) {
            System.out.println("File error occurred.");
        }
 
        // Unchecked Exception
        try {
            int result = 10 / 0;
 
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
    }
}