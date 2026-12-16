// Strategy Interface for Flying
interface FlyBehavior {
    void fly();
}

// Flying behavior implementations
class FlyWithWings implements FlyBehavior {
    public void fly() {
        System.out.println("Duck is flying with wings");
    }
}

class FlyNoWay implements FlyBehavior {
    public void fly() {
        System.out.println("Duck cannot fly");
    }
}

// Strategy Interface for Quacking
interface QuackBehavior {
    void quack();
}

// Quack behavior implementations
class Quack implements QuackBehavior {
    public void quack() {
        System.out.println("Duck says Quack");
    }
}

class Squeak implements QuackBehavior {
    public void quack() {
        System.out.println("Duck says Squeak");
    }
}

// Duck context class
class Duck {
    FlyBehavior flyBehavior;
    QuackBehavior quackBehavior;

    void performFly() {
        flyBehavior.fly();
    }

    void performQuack() {
        quackBehavior.quack();
    }

    void setFlyBehavior(FlyBehavior fb) {
        flyBehavior = fb;
    }

    void setQuackBehavior(QuackBehavior qb) {
        quackBehavior = qb;
    }
}

// Main execution class
public class DuckDemo {
    public static void main(String[] args) {
        Duck duck = new Duck();

        // Initial behaviors
        duck.setFlyBehavior(new FlyWithWings());
        duck.setQuackBehavior(new Quack());
        System.out.println("Initial Behavior:");
        duck.performFly();
        duck.performQuack();

        // Dynamically change behaviors at runtime
        duck.setFlyBehavior(new FlyNoWay());
        duck.setQuackBehavior(new Squeak());
        System.out.println("\nAfter Changing Behavior:");
        duck.performFly();
        duck.performQuack();
    }
}
