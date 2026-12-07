
import java.util.Scanner;

public class Question5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double side, area;

        System.out.print("Enter side of square: ");
        side = sc.nextDouble();

        area = side * side;

        System.out.println("Area of square = " + area);

        sc.close();
    }
}