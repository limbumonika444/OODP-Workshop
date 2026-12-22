import java.util.Scanner;
 
public class Question9 {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Enter marks (0 to 100): ");
        int marks = sc.nextInt();
 
        try {
            if (marks > 100 || marks < 0) {
                throw new IllegalArgumentException("Invalid marks entered.");
            }
 
            System.out.println("Valid marks: " + marks);
 
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
 
        sc.close();
    }
}