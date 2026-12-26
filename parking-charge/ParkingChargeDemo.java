
interface ParkingCharge {
    void calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;
    protected double totalCharge;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {

    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    public void calculateCharge() {
        if (parkingHours <= 2) {
            totalCharge = parkingHours * 20;
        } else {
            totalCharge = (2 * 20) + (parkingHours - 2) * 10;
        }
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + totalCharge);
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {

    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    public void calculateCharge() {
        if (parkingHours <= 2) {
            totalCharge = parkingHours * 50;
        } else {
            totalCharge = (2 * 50) + (parkingHours - 2) * 30;
        }
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + totalCharge);
    }
}

public class ParkingChargeDemo {
    public static void main(String[] args) {

        ParkingCharge vehicle;

        vehicle = new TwoWheeler("KA01AB1234", 4);
        vehicle.calculateCharge();
        vehicle.displayParkingDetails();

        System.out.println();

        vehicle = new FourWheeler("KA05CD5678", 3);
        vehicle.calculateCharge();
        vehicle.displayParkingDetails();
    }
}
