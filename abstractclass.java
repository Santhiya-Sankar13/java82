abstract class vehicle {
    String brand;

    void start() {
        System.out.println("Vehicle started:");
    }

    abstract void fuelType();

}

class Car extends vehicle {
    void fuelType() {
        System.out.println("diesel");
    }
}

class Bike extends vehicle {
    void fuelType() {
        System.out.println("petrol");
    }
}

public class abstractclass {
    public static void main(String[] args) {

        Car c = new Car();
        c.start();
        c.fuelType();

        Bike b = new Bike();
        b.start();
        b.fuelType();
    }
}
