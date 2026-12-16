// Shape Interface
interface Shape {
    void draw();
}

// Concrete Shape 1
class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

// Concrete Shape 2
class Rectangle implements Shape {
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

// Abstract Factory
interface ShapeFactory {
    Shape getShape(String shapeType);
}

// Concrete Factory
class ShapeFactoryImpl implements ShapeFactory {
    public Shape getShape(String shapeType) {
        if (shapeType == null)
            return null;
        if (shapeType.equalsIgnoreCase("CIRCLE"))
            return new Circle();
        if (shapeType.equalsIgnoreCase("RECTANGLE"))
            return new Rectangle();
        return null;
    }
}

// Abstract Factory Producer
class FactoryProducer {
    public static ShapeFactory getFactory() {
        return new ShapeFactoryImpl();
    }
}

// Main Class
public class AbstractFactoryDemo {
    public static void main(String[] args) {
        ShapeFactory factory = FactoryProducer.getFactory();

        Shape circle = factory.getShape("CIRCLE");
        circle.draw();

        Shape rectangle = factory.getShape("RECTANGLE");
        rectangle.draw();
    }
}
