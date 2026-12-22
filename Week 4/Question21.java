import java.io.FileReader;
import java.io.IOException;
 
public class Question21 {
    public static void main(String[] args) {
 
        FileReader file = null;
 
        try {
            file = new FileReader("data.txt");
            System.out.println("File opened successfully.");
 
        } catch (IOException e) {
            System.out.println("File error.");
 
        } finally {
 
            try {
                if (file != null) {
                    file.close();
                    System.out.println("File closed.");
                }
            } catch (IOException e) {
                System.out.println("Unable to close file.");
            }
        }
    }
}