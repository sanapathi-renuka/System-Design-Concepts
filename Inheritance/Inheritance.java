package Inheritance;
/* PROBLEM: redundant data and methods in classes that are related
class ElectricCar {
    String brand;
    String model;

    void start() {
        System.out.println("Vehicle started");
    }

    void stop() {
        System.out.println("Vehicle stopped");
    }
}

class PetrolCar {
    String brand;
    String model;

    void start() {
        System.out.println("Vehicle started");
    }

    void stop() {
        System.out.println("Vehicle stopped");
    }
}
 */

// SOLUTION: base class with common properties and behaviour
class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void startEngine() {
        System.out.println("Engine started");
    }

    public void stopEngine() {
        System.out.println("Engine stopped");
    }

    public void displayInfo() {
        System.out.println(year + "|" + brand + "|" + model);
    }
}
class ElectricCar extends Vehicle {
    private int batteryCapacity;

    public ElectricCar(String brand, String model, int year, int batteryCapacity) {
        super(brand, model, year);
        this.batteryCapacity = batteryCapacity;
    }

    public void chargeBattery() {
        System.out.println("Charging " + batteryCapacity + "kWh battery");
    }
}

class PetrolCar extends Vehicle {
    private double fuelTankSize;

    public PetrolCar(String brand, String model, int year, double fuelTankSize) {
        super(brand, model, year);
        this.fuelTankSize = fuelTankSize;
    }

    public void fillTank() {
        System.out.println("Filling " + fuelTankSize + "L fuel tank");
    }
}

public class Inheritance {
    public static void main(String[] args){
        ElectricCar electricCar = new ElectricCar("Tesla", "Model S", 2020, 100);
        PetrolCar petrolCar = new PetrolCar("Toyota", "Camry", 2020, 60);

        electricCar.displayInfo();
        electricCar.chargeBattery();

        petrolCar.displayInfo();
        petrolCar.fillTank();
    }
}

/* OUTPUT: 
2020|Tesla|Model S
Charging 100kWh battery
2020|Toyota|Camry
Filling 60.0L fuel tank
*/