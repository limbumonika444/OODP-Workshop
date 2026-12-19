package superdemo;

abstract class Shape {

    abstract void area();
}

class Circle extends Shape {

    double radius = 5;

    void area() {
        double result = 3.14 * radius * radius;
        System.out.println("Circle area: " + result);
    }
}

class Rectangle extends Shape {

    double length = 4;
    double width = 6;

    void area() {
        double result = length * width;
        System.out.println("Rectangle area: " + result);
    }
}

public class AbstractShape {

    public static void main(String[] args) {

        Shape s1 = new Circle();
        Shape s2 = new Rectangle();

        s1.area();
        s2.area();
    }
}