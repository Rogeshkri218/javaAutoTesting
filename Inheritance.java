

class Vehicle {
    void type() {
        System.out.println("This is Vehicle");
    }
}

class Car extends Vehicle {
    void brand() {
        System.out.println("This is Car");
    }
}

class ElectricCar extends Car {
    void battery() {
        System.out.println("This is Electric Car");
    }
}

class Bike extends Vehicle {
    void bikeType() {
        System.out.println("This is Bike");
    }
}

interface Engine {
    void engineType();
}

interface MusicSystem {
    void music();
}

class SmartCar implements Engine, MusicSystem {
    public void engineType() {
        System.out.println("Petrol Engine");
    }

    public void music() {
        System.out.println("Music System");
    }
}
class Inheritance {
    public static void main(String[] args) {

        System.out.println("Single Inheritance");
        Car c = new Car();
        c.type();
        c.brand();

        System.out.println("Multilevel Inheritance");
        ElectricCar e = new ElectricCar();
        e.type();
        e.brand();
        e.battery();

        System.out.println("Hierarchical Inheritance");
        Bike b = new Bike();
        b.type();
        b.bikeType();

        System.out.println(" Multiple Inheritance (Interface)");
        SmartCar s = new SmartCar();
        s.engineType();
        s.music();
    }
}