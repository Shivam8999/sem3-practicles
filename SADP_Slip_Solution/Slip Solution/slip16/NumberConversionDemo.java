import java.util.Observable;
import java.util.Observer;

@SuppressWarnings("deprecation")
class NumberData extends Observable {
    private int number;

    public void setNumber(int number) {
        this.number = number;
        setChanged();
        notifyObservers();
    }

    public int getNumber() {
        return number;
    }
}

@SuppressWarnings("deprecation")
class Hexadecimal implements Observer {
    public void update(Observable o, Object arg) {
        NumberData n = (NumberData) o;
        System.out.println("Hexadecimal : " + Integer.toHexString(n.getNumber()).toUpperCase());
    }
}

@SuppressWarnings("deprecation")
class Octal implements Observer {
    public void update(Observable o, Object arg) {
        NumberData n = (NumberData) o;
        System.out.println("Octal       : " + Integer.toOctalString(n.getNumber()));
    }
}

@SuppressWarnings("deprecation")
class Binary implements Observer {
    public void update(Observable o, Object arg) {
        NumberData n = (NumberData) o;
        System.out.println("Binary      : " + Integer.toBinaryString(n.getNumber()));
    }
}

public class NumberConversionDemo {
    public static void main(String[] args) {
        NumberData number = new NumberData();
        Hexadecimal hex = new Hexadecimal();
        Octal oct = new Octal();
        Binary bin = new Binary();

        number.addObserver(hex);
        number.addObserver(oct);
        number.addObserver(bin);

        System.out.println("Decimal : 25");
        number.setNumber(25);

        System.out.println("\nDecimal : 50");
        number.setNumber(50);
    }
}
