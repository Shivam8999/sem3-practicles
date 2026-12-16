// Slip 13: Adapter Design Pattern in Mobile Charger (Class Adapter)

/**
 * Volt class to measure volts
 */
class Volt {
    private int volts;

    public Volt(int volts) {
        this.volts = volts;
    }

    public int getVolts() {
        return volts;
    }

    public void setVolts(int volts) {
        this.volts = volts;
    }

    @Override
    public String toString() {
        return volts + "V";
    }
}

/**
 * Socket class producing constant volts of 120V
 */
class Socket {
    public Volt getVolt() {
        return new Volt(120);
    }
}

/**
 * Target SocketAdapter interface
 * Can produce 3 volts, 12 volts, and default 120 volts
 */
interface SocketAdapter {
    Volt get120Volt();
    Volt get12Volt();
    Volt get3Volt();
}

/**
 * Class Adapter implementation:
 * Extends Socket (Adaptee) and implements SocketAdapter (Target)
 */
class SocketClassAdapterImpl extends Socket implements SocketAdapter {

    @Override
    public Volt get120Volt() {
        return getVolt();
    }

    @Override
    public Volt get12Volt() {
        Volt v = getVolt();
        return convertVolt(v, 10);
    }

    @Override
    public Volt get3Volt() {
        Volt v = getVolt();
        return convertVolt(v, 40);
    }

    private Volt convertVolt(Volt v, int factor) {
        return new Volt(v.getVolts() / factor);
    }
}

/**
 * Client demo to test Mobile Charger Adapter
 */
public class MobileChargerDemo {
    public static void main(String[] args) {
        System.out.println("=== Testing Mobile Charger (Class Adapter Pattern) ===");
        SocketAdapter adapter = new SocketClassAdapterImpl();

        Volt v120 = adapter.get120Volt();
        Volt v12 = adapter.get12Volt();
        Volt v3 = adapter.get3Volt();

        System.out.println("Default Socket Output       : " + v120);
        System.out.println("Mobile Charger Output (3V)  : " + v3);
        System.out.println("Device Charger Output (12V) : " + v12);
        System.out.println("Successfully converted 120V input to required voltage levels!");
    }
}
