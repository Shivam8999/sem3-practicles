// Subsystems
class DvdPlayer {
    public void on() { System.out.println("DVD Player ON"); }
    public void play(String movie) { System.out.println("Playing movie: " + movie); }
    public void off() { System.out.println("DVD Player OFF"); }
}

class Projector {
    public void on() { System.out.println("Projector ON"); }
    public void wideScreenMode() { System.out.println("Projector in Widescreen Mode"); }
    public void off() { System.out.println("Projector OFF"); }
}

class TheaterLights {
    public void dim(int level) { System.out.println("Theater Lights dim to " + level + "%"); }
    public void on() { System.out.println("Theater Lights ON"); }
}

class Amplifier {
    public void on() { System.out.println("Amplifier ON"); }
    public void setVolume(int level) { System.out.println("Amplifier volume set to " + level); }
    public void off() { System.out.println("Amplifier OFF"); }
}

// Facade
class HomeTheaterFacade {
    private DvdPlayer dvd;
    private Projector projector;
    private TheaterLights lights;
    private Amplifier amp;

    public HomeTheaterFacade(DvdPlayer dvd, Projector projector, TheaterLights lights, Amplifier amp) {
        this.dvd = dvd;
        this.projector = projector;
        this.lights = lights;
        this.amp = amp;
    }

    public void watchMovie(String movie) {
        System.out.println("Get ready to watch a movie...");
        lights.dim(10);
        projector.on();
        projector.wideScreenMode();
        amp.on();
        amp.setVolume(5);
        dvd.on();
        dvd.play(movie);
    }

    public void endMovie() {
        System.out.println("Shutting movie theater down...");
        lights.on();
        projector.off();
        amp.off();
        dvd.off();
    }
}

// Main class
public class HomeTheaterDemo {
    public static void main(String[] args) {
        DvdPlayer dvd = new DvdPlayer();
        Projector projector = new Projector();
        TheaterLights lights = new TheaterLights();
        Amplifier amp = new Amplifier();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(dvd, projector, lights, amp);

        homeTheater.watchMovie("Inception");
        System.out.println();
        homeTheater.endMovie();
    }
}
