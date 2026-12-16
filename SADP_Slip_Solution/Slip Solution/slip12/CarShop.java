// Component Interface
interface Car {
    void assemble();
}

// Concrete Component
class BasicCar implements Car {
    public void assemble() {
        System.out.print("Basic Car.");
    }
}

// Abstract Decorator
abstract class CarDecorator implements Car {
    protected Car car;

    public CarDecorator(Car car) {
        this.car = car;
    }

    public void assemble() {
        this.car.assemble();
    }
}

// Concrete Decorator 1: SportsCar
class SportsCar extends CarDecorator {
    public SportsCar(Car car) {
        super(car);
    }

    public void assemble() {
        super.assemble();
        System.out.print(" Adding features of Sports Car.");
    }
}

// Concrete Decorator 2: LuxuryCar
class LuxuryCar extends CarDecorator {
    public LuxuryCar(Car car) {
        super(car);
    }

    public void assemble() {
        super.assemble();
        System.out.print(" Adding features of Luxury Car.");
    }
}

// Client / Main Class
public class CarShop {
    public static void main(String[] args) {
        System.out.println("----- Basic Car -----");
        Car basicCar = new BasicCar();
        basicCar.assemble();
        System.out.println("\n");

        System.out.println("----- Sports Car -----");
        Car sportsCar = new SportsCar(new BasicCar());
        sportsCar.assemble();
        System.out.println("\n");

        System.out.println("----- Sports Luxury Car -----");
        Car sportsLuxuryCar = new SportsCar(new LuxuryCar(new BasicCar()));
        sportsLuxuryCar.assemble();
        System.out.println();
    }
}
