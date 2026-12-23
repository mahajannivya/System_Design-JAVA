package factoryDesignImplementation;

interface vehicle{
  void start();
}

class bike implements vehicle{
    @Override
    public void start() {
        System.out.println("Vehicle is bike");
    }
}

class car implements  vehicle{
    @Override
    public void start() {
        System.out.println("Vehicle is Car");
    }
}

class truck implements vehicle{
    @Override
    public void start() {
        System.out.println("vehicle is Truck");
    }
}
class vehicleFactory {
    public static vehicle getvehicle(String type){
        if (type.equalsIgnoreCase("car")) {
            return new car();
        }
        if (type.equalsIgnoreCase("truck")) {
            return new truck();
        }
        if (type.equalsIgnoreCase("bike")) {
            return new bike();
        }

        throw new IllegalArgumentException("Invalid vehicle type");
    }
}
public class FDI {
    public static void main(String[] args) {
        vehicle v = vehicleFactory.getvehicle("car");
        v.start();
        vehicle v1 = vehicleFactory.getvehicle("bike");
        v1.start();
        vehicle v2 = vehicleFactory.getvehicle("truck");
        v2.start();
    }
}
