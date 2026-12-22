package solidPrincipleImplementation.ISP;

interface Worker {
    void work();
    void eat();
    void sleep();
}

class Human implements Worker {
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

class Robot implements Worker {
    public void work() {
        System.out.println("Robot is working");
    }

    public void eat() {
        throw new UnsupportedOperationException("Robot does not eat");
    }

    public void sleep() {
        throw new UnsupportedOperationException("Robot does not sleep");
    }
}
class ispViolated{
    public static void main(String[] args) {
        Human h=new Human();
        h.eat();
        h.sleep();
        h.work();

        Robot r=new Robot();
        r.work();
        r.eat();
        r.sleep();

    }
}