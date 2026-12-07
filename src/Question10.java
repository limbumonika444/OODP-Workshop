
import java.util.Scanner;

public class Question10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int quantity;
        double price, totalCost;

        System.out.print("Enter quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter price: ");
        price = sc.nextDouble();

        totalCost = quantity * price;

        System.out.println("Total cost = " + totalCost);

        sc.close();
    }
}