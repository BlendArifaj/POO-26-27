package challenges.java_10.detyra_01;

import java.util.ArrayList;

class Vehicle {

    private String plateNumber;
    private String ownerName;
    private int entryTime;
    private int exitTime;
    private double hourlyRate;

    private static int totalVehicles = 0;
    private static final int FREE_MINUTES = 15;

    protected Vehicle(String plateNumber, String ownerName,
                      int entryTime, int exitTime, double hourlyRate) {
        this.plateNumber = plateNumber;
        this.ownerName = ownerName;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.hourlyRate = hourlyRate;

        totalVehicles++;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public static int getTotalVehicles() {
        return totalVehicles;
    }

    public int getParkingDuration() {
        return exitTime - entryTime;
    }

    public int getBillableHours() {
        int minutes = Math.max(0, getParkingDuration() - FREE_MINUTES);

        return (int) Math.ceil(minutes / 60.0);
    }

    public double calculateFee() {
        return getBillableHours() * hourlyRate;
    }

    public boolean isValidPlate() {
        if (plateNumber == null || plateNumber.length() != 9) {
            return false;
        }

        if (plateNumber.charAt(2) != '-' ||
                plateNumber.charAt(6) != '-') {
            return false;
        }

        return containsOnlyDigits(plateNumber.substring(0, 2))
                && containsOnlyDigits(plateNumber.substring(3, 6))
                && containsOnlyUppercaseLetters(plateNumber.substring(7, 9));
    }

    private boolean containsOnlyDigits(String value) {
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);

            if (c < '0' || c > '9') {
                return false;
            }
        }

        return true;
    }

    private boolean containsOnlyUppercaseLetters(String value) {
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);

            if (c < 'A' || c > 'Z') {
                return false;
            }
        }

        return true;
    }

    @Override
    public String toString() {
        return plateNumber + " | " + ownerName
                + " | Duration: " + getParkingDuration() + " min"
                + " | Fee: " + String.format("%.2f", calculateFee()) + " EUR";
    }
}


class Car extends Vehicle {

    public Car(String plateNumber, String ownerName,
               int entryTime, int exitTime) {
        super(plateNumber, ownerName, entryTime, exitTime, 1.50);
    }

    @Override
    public double calculateFee() {
        double fee = super.calculateFee();

        if (getParkingDuration() > 300) {
            fee *= 0.85;
        }

        return fee;
    }
}


class Motorcycle extends Vehicle {

    public Motorcycle(String plateNumber, String ownerName,
                      int entryTime, int exitTime) {
        super(plateNumber, ownerName, entryTime, exitTime, 0.80);
    }

    @Override
    public double calculateFee() {
        double fee = super.calculateFee();

        return fee == 0 ? 0 : Math.max(1.0, fee);
    }
}


class ElectricCar extends Vehicle {

    private double energyConsumed;

    public ElectricCar(String plateNumber, String ownerName,
                       int entryTime, int exitTime,
                       double energyConsumed) {

        super(plateNumber, ownerName, entryTime, exitTime, 1.0);

        this.energyConsumed = energyConsumed;
    }

    @Override
    public double calculateFee() {
        return super.calculateFee() + energyConsumed * 0.25;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Energy: " + energyConsumed + " kWh";
    }
}



class Parking {

    private String name;
    private int capacity;
    private ArrayList<Vehicle> vehicles;

    public Parking(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.vehicles = new ArrayList<>();
    }

    public boolean registerVehicle(Vehicle vehicle) {
        if (vehicles.size() >= capacity ||
                containsVehicle(vehicle.getPlateNumber())) {
            return false;
        }

        vehicles.add(vehicle);
        return true;
    }

    public boolean containsVehicle(String plateNumber) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getPlateNumber().equalsIgnoreCase(plateNumber)) {
                return true;
            }
        }

        return false;
    }

    public double calculateTotalRevenue() {
        double total = 0;

        for (Vehicle vehicle : vehicles) {
            if (vehicle.isValidPlate()) {
                total += vehicle.calculateFee();
            }
        }

        return total;
    }

    public Vehicle getLongestParkedVehicle() {
        Vehicle result = null;

        for (Vehicle vehicle : vehicles) {
            if (vehicle.isValidPlate() && (result == null ||
                    vehicle.getParkingDuration() > result.getParkingDuration())) {
                result = vehicle;
            }
        }

        return result;
    }

    public void searchByOwner(String query) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getOwnerName().toLowerCase()
                    .contains(query.toLowerCase())) {
                System.out.println(vehicle);
            }
        }
    }

    public void printInvalidVehicles() {
        for (Vehicle vehicle : vehicles) {
            if (!vehicle.isValidPlate()) {
                System.out.println(vehicle);
            }
        }
    }

    public void printVehicles() {
        System.out.println("Parking: " + name);

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }
    }

    public int getRegisteredVehicles() {
        return vehicles.size();
    }

    public int getAvailableSpaces() {
        return capacity - vehicles.size();
    }
}


public class ParkingApp {

    public static void main(String[] args) {

        Parking parking = new Parking("Prishtina Parking", 10);

        parking.registerVehicle(
                new Car("01-123-AB", "Arben Krasniqi", 480, 550));

        parking.registerVehicle(
                new Car("01-456-CD", "Dren Berisha", 480, 850));

        parking.registerVehicle(
                new Motorcycle("02-789-EF", "Arta Gashi", 600, 640));

        parking.registerVehicle(
                new ElectricCar("03-321-GH", "Blerim Hoxha", 600, 615, 8));

        parking.registerVehicle(
                new Car("01-12X-AB", "Besnik Gashi", 480, 600));

        parking.registerVehicle(
                new ElectricCar("04-321-CD", "Luan Krasniqi", 600, 740, 12));

        // Attempt to register a duplicate vehicle
        boolean registered = parking.registerVehicle(
                new Car("01-123-AB", "Another Owner", 500, 600));

        System.out.println("Duplicate registered: " + registered);

        System.out.println("\n--- All vehicles ---");
        parking.printVehicles();

        System.out.println("\n--- Invalid plates ---");
        parking.printInvalidVehicles();

        System.out.println("\n--- Total revenue ---");
        System.out.printf("%.2f EUR%n", parking.calculateTotalRevenue());

        System.out.println("\n--- Longest parked vehicle ---");
        System.out.println(parking.getLongestParkedVehicle());

        System.out.println("\n--- Search by owner ---");
        parking.searchByOwner("krasniqi");

        System.out.println("\n--- Statistics ---");
        System.out.println("Created vehicles: " + Vehicle.getTotalVehicles());
        System.out.println("Registered vehicles: " + parking.getRegisteredVehicles());
        System.out.println("Available spaces: " + parking.getAvailableSpaces());
    }
}