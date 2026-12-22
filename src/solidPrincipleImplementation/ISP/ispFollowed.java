package solidPrincipleImplementation.ISP;

interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

interface Sleepable {
    void sleep();
}

class Humans implements Workable, Eatable, Sleepable {

    public void work() {
        System.out.println("Human is working");
    }

    public void eat() {
        System.out.println("Human is eating");
    }

    public void sleep() {
        System.out.println("Human is sleeping");
    }
}

class Robots implements Workable {

    public void work() {
        System.out.println("Robot is working");
    }
}

public class ispFollowed {
    public static void main(String[] args) {

        Humans h = new Humans();
        h.work();
        h.eat();
        h.sleep();

        Robots r = new Robots();
        r.work();
    }
}