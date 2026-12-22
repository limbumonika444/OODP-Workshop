import java.util.InputMismatchException;
import java.util.Scanner;
 
public class Question19 {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
        boolean valid = false;
 
        while (!valid) {
 
            try {
                System.out.print("Enter your age: ");
                int age = sc.nextInt();
 
                System.out.println("Your age is: " + age);
                valid = true;
 
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.next();
            }
        }
 
        sc.close();
    }
}