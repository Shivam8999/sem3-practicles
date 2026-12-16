class Singleton {
    // Volatile variable ensures visibility among threads
    private static volatile Singleton instance;

    // Private constructor
    private Singleton() {
        System.out.println("Singleton Object Created");
    }

    // Thread-safe getInstance() method
    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    // Sample method
    public void display() {
        System.out.println("Singleton Instance: " + this);
    }
}

class MyThread extends Thread {
    public void run() {
        Singleton obj = Singleton.getInstance();
        obj.display();
    }
}

public class SingletonDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();
        MyThread t4 = new MyThread();
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
