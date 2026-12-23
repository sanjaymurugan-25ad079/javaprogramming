class Vehicle {
    void start() {
        System.out.println("Vehicle starts.");
    }

    void stop() {
        System.out.println("Vehicle stops.");
    }
}


class Car extends Vehicle {
    void drive() {
        System.out.println("Car runs on 4 wheels.");
    }
}

class Bike extends Vehicle {
    void ride() {
        System.out.println("Bike runs on 2 wheels.");
    }
}

class Truck extends Vehicle {
    void load() {
        System.out.println("Truck carries goods.");
    }
}


class Main {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.drive();
        c.stop();

        Bike b = new Bike();
        b.start();
        b.ride();
        b.stop();

    }
}    