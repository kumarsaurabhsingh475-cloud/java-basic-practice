package oops.inheritance;

// Parent class
class Vehicle {
    String brand = "Generic Vehicle";
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

// Child class
class Car extends Vehicle {
    String model = "Sedan";
    @Override
    void start() {
        System.out.println("Car is starting with ignition...");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.start(); // Output: Vehicle is starting...

        Car c = new Car();
        c.start(); // Output: Car is starting with ignition...
        System.out.println("Brand: " + c.brand + ", Model: " + c.model);
    }
}