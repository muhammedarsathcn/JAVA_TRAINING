/**
 * This the program to implement Multi-level inheritance
 */
abstract class Vehicle {

    String brand;
    int seats;
    String model;


    Vehicle(String brand, int seats, String model) {
        this.brand = brand;
        this.seats = seats;
        this.model = model;
    }


    /**
     * Function to drive the vehicle
     *
     */
    void drive() {
        System.out.println("Vehicle is started");
    }


    @Override
    public String toString() {
        return "Vehicle" + "Brand='" + brand + '\'' + ", seats=" + seats + ", model='" + model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}


abstract class Car extends Vehicle {

    Car(String brand, int seats, String model) {
        super(brand, seats, model);
    }


}

class FuelCar extends Car {

    String fuelType;

    FuelCar(String carBrand, int seats, String model, String fuelType) {
        super(carBrand, seats, model);
        this.fuelType = fuelType;
    }


    public String toString() {
        return super.toString() + " Fuel type='" + fuelType + "'";
    }


    /**
     * function to change the fuel type
     *
     * @param fuelType which need to update or set
     *
     */

    void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }


    /**
     * Override function from the Vehicle class to run the fuel car
     *
     */
    void drive() {
        System.out.println("Vehicle car is started to moving....");
    }

}

class ElectricCar extends Car {
    String batteryCapacity;

    ElectricCar(String carBrand, int seats, String model, String batteryCapactiy) {
        super(carBrand, seats, model);
        this.batteryCapacity = batteryCapactiy;
    }

    public String toString() {
        return super.toString() + " Battery Capacity='" + batteryCapacity + "'";
    }


    /**
     * Override function from the Vehicle class to run the electric car
     *
     */
    void drive() {
        System.out.println("Electric Car is started to moving....");
    }


    /***
     * function to edit the battery capacity
     *
     * @param  batteryCapacity is which need to update
     */

    void setBatteryCapacity(String batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }


}

class VehicleImplementation {
    public static void main(String[] args) {
        FuelCar car = new FuelCar("Benz", 5, "Hatchback", "Diesel");
        ElectricCar evVehicle = new ElectricCar("Tesla", 5, "SUV", "500kwh");

        car.drive();
        evVehicle.drive();

        car.setFuelType("Petrol");
        evVehicle.setBatteryCapacity("2000kwh");

        System.out.println(car);
        System.out.println(evVehicle);

    }
}
