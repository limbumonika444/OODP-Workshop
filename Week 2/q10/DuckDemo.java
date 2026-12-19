package q10;

interface Swimable {

    void swim();
}

interface Flyable {

    void fly();
}

class Duck implements Swimable, Flyable {

    public void swim() {
        System.out.println("Duck can swim.");
    }

    public void fly() {
        System.out.println("Duck can fly.");
    }
}

public class DuckDemo {

    public static void main(String[] args) {

        Duck d = new Duck();

        d.swim();
        d.fly();
    }
}