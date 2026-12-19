package q9;

interface Runnable {

    void run();
}

class Car implements Runnable {

    public void run() {
        System.out.println("Car is running.");
    }
}

public class RunnableDemo {

    public static void main(String[] args) {

        Car c = new Car();

        c.run();
    }
}