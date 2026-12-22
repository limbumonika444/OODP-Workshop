import java.io.IOException;

public class Question15 {

    static void methodOne() throws IOException {
        throw new IOException("File problem.");
    }

    static void methodTwo() throws IOException {
        methodOne();
    }

    public static void main(String[] args) {

        try {
            methodTwo();

        } catch (IOException e) {
            System.out.println("Exception handled in main.");
        }
    }
}