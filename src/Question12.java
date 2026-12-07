
class Rectangle {

    double width;
    double height;

    Rectangle(double width, double height) {

        this.width = width;
        this.height = height;
    }

    public String toString() {

        return "Width: " + width +
               ", Height: " + height;
    }
}

public class Question12 {

    public static void main(String[] args) {

        Rectangle rectangle1 = new Rectangle(10, 5);

        System.out.println(rectangle1);
    }
}