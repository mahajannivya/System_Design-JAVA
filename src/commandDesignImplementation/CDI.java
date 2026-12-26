package commandDesignImplementation;

interface Command{
 void execute();
}
class Television {

    void turnOn() {
        System.out.println("TV is ON");
    }

    void turnOff() {
        System.out.println("TV is OFF");
    }

    void increaseVolume() {
        System.out.println("Volume Increased");
    }
}

class TurnOnCommand implements Command {

    private Television tv;

    TurnOnCommand(Television tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.turnOn();
    }
}
class TurnOffCommand implements Command {

    private Television tv;

    TurnOffCommand(Television tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.turnOff();
    }
}

class IncreaseVolumeCommand implements Command {

    private Television tv;

    IncreaseVolumeCommand(Television tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.increaseVolume();
    }
}

class RemoteControl {

    private Command command;

    void setCommand(Command command) {
        this.command = command;
    }

    void pressButton() {
        command.execute();
    }
}

public class CDI {
    public static void main(String[] args) {
        Television tv = new Television();

        RemoteControl remote = new RemoteControl();

        remote.setCommand(new TurnOnCommand(tv));
        remote.pressButton();


        remote.setCommand(new TurnOffCommand(tv));
        remote.pressButton();

        remote.setCommand(new IncreaseVolumeCommand(tv));
        remote.pressButton();

    }
}
