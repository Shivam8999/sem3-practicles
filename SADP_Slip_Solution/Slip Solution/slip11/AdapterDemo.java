// Target Interface
interface BeatModel {
    void on();
    void off();
    void setBPM(int bpm);
    int getBPM();
}

// Adaptee
class HeartModel {
    private int heartRate = 72;

    public int getHeartRate() {
        return heartRate;
    }

    public void startHeart() {
        System.out.println("Heart is beating...");
    }

    public void stopHeart() {
        System.out.println("Heart stopped.");
    }
}

// Adapter
class HeartAdapter implements BeatModel {
    private HeartModel heart;

    public HeartAdapter(HeartModel heart) {
        this.heart = heart;
    }

    public void on() {
        heart.startHeart();
    }

    public void off() {
        heart.stopHeart();
    }

    public void setBPM(int bpm) {
        System.out.println("Heart rate cannot be directly changed.");
    }

    public int getBPM() {
        return heart.getHeartRate();
    }
}

// Client
public class AdapterDemo {
    public static void main(String[] args) {
        HeartModel heart = new HeartModel();
        // Adapter converts HeartModel into BeatModel
        BeatModel beatModel = new HeartAdapter(heart);

        beatModel.on();
        System.out.println("Current BPM: " + beatModel.getBPM());
        beatModel.setBPM(80);
        beatModel.off();
    }
}
