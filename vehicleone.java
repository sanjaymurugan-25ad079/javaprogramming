 class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a Vroom Vroom sound");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike starts with a Broom Broom sound");
    }
}

class Bus extends Vehicle {
    @Override
    void start() {
        System.out.println("Bus starts with a Hoon Hoon sound");
    }
}

public class vehicleone {
    public static void main(String[] args) {

        Car c = new Car();
        Bike b = new Bike();
        Bus bus = new Bus();

        c.start();
        b.start();
        bus.start();
    }
}




