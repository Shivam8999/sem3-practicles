// Slip 5

import java.util.*;

// Adapter Class
class EnumerationIterator implements Iterator<Object> {

    private Enumeration<?> enumeration;

    public EnumerationIterator(Enumeration<?> enumeration) {
        this.enumeration = enumeration;
    }

    @Override
    public boolean hasNext() {
        return enumeration.hasMoreElements();
    }

    @Override
    public Object next() {
        return enumeration.nextElement();
    }
}

// Main Class
public class AdapterDemo {
    public static void main(String[] args) {

        Vector<String> fruits = new Vector<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");

        Enumeration<String> enumeration = fruits.elements();

        Iterator<Object> iterator =
                new EnumerationIterator(enumeration);

        System.out.println("Fruits:");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
