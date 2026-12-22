import java.io.IOException;
 
public class Question10 {
 
    static void checkFile() throws IOException {
        throw new IOException("File problem.");
    }
 
    public static void main(String[] args) {
 
        try {
            checkFile();
 
        } catch (IOException e) {
            System.out.println("Exception handled.");
            System.out.println(e.getMessage());
        }
    }
}
 