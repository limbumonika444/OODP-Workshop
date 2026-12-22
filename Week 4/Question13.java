import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
 
public class Question13 {
    public static void main(String[] args) {
 
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
 
            String line = br.readLine();
 
            System.out.println("File content: " + line);
 
        } catch (IOException e) {
            System.out.println("File reading error.");
        }
    }
}