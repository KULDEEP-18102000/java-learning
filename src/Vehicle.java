public abstract class Vehicle {

    abstract void start();

    void fuelType(){
        System.out.println("fuel type is fule only");
    }
}

class Car extends Vehicle{
    @Override
    void start(){
        System.out.println("Car starts with clutch and gear");
    }
}

class Bike extends Vehicle{
    @Override
    void start(){
        System.out.println("Bike starts with kick and self start also");
    }
}
