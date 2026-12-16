// Command Interface with Undo
interface Command {
    void execute();
    void undo();
}

// Receiver
class CeilingFan {
    private int speed = 0;

    public void high() {
        speed = 3;
        System.out.println("Ceiling Fan is on HIGH");
    }

    public void medium() {
        speed = 2;
        System.out.println("Ceiling Fan is on MEDIUM");
    }

    public void off() {
        speed = 0;
        System.out.println("Ceiling Fan is OFF");
    }

    public int getSpeed() {
        return speed;
    }
}

// Concrete Command
class CeilingFanHighCommand implements Command {
    private CeilingFan fan;
    private int prevSpeed;

    public CeilingFanHighCommand(CeilingFan fan) {
        this.fan = fan;
    }

    public void execute() {
        prevSpeed = fan.getSpeed();
        fan.high();
    }

    public void undo() {
        if (prevSpeed == 0) fan.off();
        else if (prevSpeed == 2) fan.medium();
        else if (prevSpeed == 3) fan.high();
        System.out.println("Undo: Restored previous speed");
    }
}

// Invoker
class RemoteControlWithUndo {
    private Command command;
    private Command undoCommand;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
        undoCommand = command;
    }

    public void pressUndo() {
        if (undoCommand != null) {
            undoCommand.undo();
        }
    }
}

// Main Class
public class CeilingFanUndoDemo {
    public static void main(String[] args) {
        CeilingFan fan = new CeilingFan();
        Command fanHigh = new CeilingFanHighCommand(fan);

        RemoteControlWithUndo remote = new RemoteControlWithUndo();

        remote.setCommand(fanHigh);
        remote.pressButton();

        remote.pressUndo();
    }
}
