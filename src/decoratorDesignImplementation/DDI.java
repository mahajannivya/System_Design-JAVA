package decoratorDesignImplementation;

interface Beverage {
    String getDescription();
    double getCost();
}

class Coffee implements Beverage {

    public String getDescription() {
        return "Coffee";
    }
    public double getCost() {
        return 50;
    }
}

abstract class BeverageDecorator implements Beverage {

    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
}

class MilkDecorator extends BeverageDecorator {

    public MilkDecorator(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + " + Milk";
    }

    public double getCost() {
        return beverage.getCost() + 20;
    }
}
class SugarDecorator extends BeverageDecorator {

    public SugarDecorator(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + " + Sugar";
    }

    public double getCost() {
        return beverage.getCost() + 10;
    }
}


public class DDI {
    public static void main(String[] args) {

        Beverage coffee = new Coffee();

        coffee = new MilkDecorator(coffee);

        coffee = new SugarDecorator(coffee);

        System.out.println(coffee.getDescription());
        System.out.println(coffee.getCost());
    }
}
