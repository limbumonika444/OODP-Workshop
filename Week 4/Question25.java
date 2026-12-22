import java.io.IOException;
 
public class Question25 {
 
    static void readFile() throws IOException {
        throw new IOException("File problem.");
    }
 
    static void checkNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Negative number is not allowed.");
        }
        System.out.println("Number: " + number);
    }
 
    public static void main(String[] args) {
 
        try {
            readFile();
 
        } catch (IOException e) {
            System.out.println("throws example: " + e.getMessage());
        }
 
        try {
            checkNumber(-5);
 
        } catch (IllegalArgumentException e) {
            System.out.println("throw example: " + e.getMessage());
        }
    }
}