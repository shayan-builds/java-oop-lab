
abstract class Vehicle {

    protected String vehicleNumber;
    protected String brand;
    protected int rentalDays;

    Vehicle(String vehicleNumber, String brand, int rentalDays) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalDays = rentalDays;
    }

    abstract double calculateRent();

    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Total Rent: Rs." + calculateRent());
    }
}

class Car extends Vehicle {

    Car(String vehicleNumber, String brand, int rentalDays) {
        super(vehicleNumber, brand, rentalDays);
    }

    double calculateRent() {
        return rentalDays * 2000;
    }
}

class Bike extends Vehicle {

    Bike(String vehicleNumber, String brand, int rentalDays) {
        super(vehicleNumber, brand, rentalDays);
    }

    double calculateRent() {
        return rentalDays * 500;
    }
}

class Truck extends Vehicle {

    Truck(String vehicleNumber, String brand, int rentalDays) {
        super(vehicleNumber, brand, rentalDays);
    }

    double calculateRent() {
        return rentalDays * 3500;
    }
}

public class VehicleRentalDemo {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Car("KA01AB1234", "Toyota", 3),
            new Bike("KA02CD5678", "Honda", 2),
            new Truck("KA03EF9012", "Tata", 4)
        };

        double totalRevenue = 0;

        for (Vehicle v : vehicles) {
            v.displayDetails();

            totalRevenue += v.calculateRent();

            System.out.println("----------------------");
        }

        System.out.println("Total Rental Revenue: Rs." + totalRevenue);
    }
}
