interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird can fly.");
    }
}

class Animal2 {
    public void eat() {
        System.out.println("Animal can eat.");
    }
}

class Eagle extends Animal2 implements Flyable {
    public void fly() {
        System.out.println("Eagle can fly.");
    }
}

public class HybridInheritance {
    public static void main(String[] args) {
        Eagle e = new Eagle();
        e.eat();   
        e.fly();   
    }
}