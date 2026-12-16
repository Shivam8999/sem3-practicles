// Command Interface
interface Command {
    void execute();
}

// Receivers
class Light {
    public void on() { System.out.println("Light is ON"); }
    public void off() { System.out.println("Light is OFF"); }
}

class GarageDoor {
    public void up() { System.out.println("Garage Door is UP"); }
}

class Stereo {
    public void on() { System.out.println("Stereo is ON"); }
    public void setCD() { System.out.println("Stereo is set for CD input"); }
    public void setVolume(int volume) { System.out.println("Stereo volume set to " + volume); }
}

// Concrete Commands
class LightOnCommand implements Command {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
}

class LightOffCommand implements Command {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
}

class GarageDoorUpCommand implements Command {
    private GarageDoor garageDoor;
    public GarageDoorUpCommand(GarageDoor garageDoor) { this.garageDoor = garageDoor; }
    public void execute() { garageDoor.up(); }
}

class StereoOnWithCDCommand implements Command {
    private Stereo stereo;
    public StereoOnWithCDCommand(Stereo stereo) { this.stereo = stereo; }
    public void execute() {
        stereo.on();
        stereo.setCD();
        stereo.setVolume(11);
    }
}

// Invoker Class - Remote Control
class RemoteControl {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }
}

// Main Class
public class CommandPatternDemo {
    public static void main(String[] args) {
        Light light = new Light();
        GarageDoor garageDoor = new GarageDoor();
        Stereo stereo = new Stereo();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        Command garageUp = new GarageDoorUpCommand(garageDoor);
        Command stereoCD = new StereoOnWithCDCommand(stereo);

        RemoteControl remote = new RemoteControl();

        remote.setCommand(lightOn);
        remote.pressButton();

        remote.setCommand(lightOff);
        remote.pressButton();

        remote.setCommand(garageUp);
        remote.pressButton();

        remote.setCommand(stereoCD);
        remote.pressButton();
    }
}
