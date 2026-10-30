package com.mycompany.project1;
import java.util.Scanner;   

    public class Main {
    static Scanner input = new Scanner(System.in);
    static RideSharingSystem system = new RideSharingSystem();

    public static void main(String[] args) {
        // load the three files before showing the menu
        if (!system.loadRidersFromCSV("riders_100.csv"))
            System.out.println("Could not open riders_100.csv");
        if (!system.loadDriversFromCSV("drivers_30.csv"))
            System.out.println("Could not open drivers_30.csv");
        if (!system.loadRidesFromCSV("rides_40.csv"))
            System.out.println("Could not open rides_40.csv");

        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    printRiders(system.getAllRiders());
                    break;
                case 2:
                    printRiders(system.searchRidersByHomeCity(readText("Home city: ")));
                    break;
                case 3:
                    printRiders(system.searchRidersByName(readText("Full name: ")));
                    break;
                case 4:
                    addRider();
                    break;
                case 5:
                    printDrivers(system.getAllDrivers());
                    break;
                case 6:
                    VehicleType type = readVehicleType();
                    if (type != null)
                        printDrivers(system.searchDriversByVehicleType(type));
                    break;
                case 7:
                    addDriver();
                    break;
                case 8:
                    printRides(system.getAllRidesAlphabetically());
                    break;
                case 9:
                    String location = readText("Pickup location: ");
                    printRides(system.searchRidesByPickupLocation(location));
                    break;
                case 10:
                    printRides(system.searchRidesByRiderName(readText("Rider full name: ")));
                    break;
                case 11:
                    String place = readText("Pickup location of the shared ride: ");
                    printRiders(system.getSharedRideParticipants(place));
                    break;
                case 12:
                    addRide();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Wrong choice, try again.");
            }
        } while (choice != 0);
    }

    static void printMenu() {
        System.out.println();
        System.out.println("===== Ride-Sharing System =====");
        System.out.println("1. List all riders");
        System.out.println("2. Search for riders by home city");
        System.out.println("3. Search for riders by name");
        System.out.println("4. Add a rider");
        System.out.println("5. List all drivers");
        System.out.println("6. Search for drivers by vehicle type");
        System.out.println("7. Add a driver");
        System.out.println("8. List all rides alphabetically by pickup location");
        System.out.println("9. Search for rides by pickup location");
        System.out.println("10. Search for rides by rider name");
        System.out.println("11. List the participants of a shared ride by pickup location");
        System.out.println("12. Add a ride");
        System.out.println("0. Exit");
    }

    // ---------------- printing: the user template on the returned list

    static void printRiders(LinkedList<IRider> list) {
        if (list.empty()) {
            System.out.println("No results found.");
            return;
        }
        list.findFirst();
        while (!list.last()) {
            System.out.println(list.retrieve());
            list.findNext();
        }
        System.out.println(list.retrieve());          // the last element
    }

    static void printDrivers(LinkedList<IDriver> list) {
        if (list.empty()) {
            System.out.println("No results found.");
            return;
        }
        list.findFirst();
        while (!list.last()) {
            System.out.println(list.retrieve());
            list.findNext();
        }
        System.out.println(list.retrieve());
    }

    static void printRides(LinkedList<IRide> list) {
        if (list.empty()) {
            System.out.println("No results found.");
            return;
        }
        list.findFirst();
        while (!list.last()) {
            System.out.println(list.retrieve());
            list.findNext();
        }
        System.out.println(list.retrieve());
    }

    // ---------------- the three "add" options

    static void addRider() {
        int id = readInt("Rider ID: ");
        String name = readText("Full name: ");
        String email = readText("Email: ");
        String phone = readText("Phone (10 digits): ");
        String city = readText("Home city: ");
        try {
            // the constructor throws an exception if the phone is wrong
            Rider rider = new Rider(id, name, email, phone, city);
            if (system.addRider(rider))
                System.out.println("Rider added.");
            else
                System.out.println("Failed: this ID or this email is already used.");
        } catch (IllegalArgumentException e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }

    static void addDriver() {
        int id = readInt("Driver ID: ");
        String name = readText("Full name: ");
        String phone = readText("Phone (10 digits): ");
        String plate = readText("Vehicle plate (like ABC1234): ");
        VehicleType type = readVehicleType();
        if (type == null)
            return;
        try {
            // the constructor throws an exception if the phone or the plate is wrong
            Driver driver = new Driver(id, name, phone, plate, type);
            if (system.addDriver(driver))
                System.out.println("Driver added.");
            else
                System.out.println("Failed: this ID or this plate is already used.");
        } catch (IllegalArgumentException e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }

    static void addRide() {
        String kind = readText("Private or shared ride? (P/S): ").toUpperCase();
        if (!kind.equals("P") && !kind.equals("S")) {
            System.out.println("Failed: answer P or S.");
            return;
        }
        String pickupLocation = readText("Pickup location: ");
        String pickupText = readText("Pickup date/time (MM/DD/YYYY HH:MM): ");
        String dropoffText = readText("Drop-off date/time (MM/DD/YYYY HH:MM): ");
        String dropoffLocation = readText("Drop-off location: ");
        int driverId = readInt("Driver ID: ");

        IDateTime pickupTime;
        IDateTime dropoffTime;
        try {
            pickupTime = DateTime.parse(pickupText);
            dropoffTime = DateTime.parse(dropoffText);
        } catch (Exception e) {
            System.out.println("Failed: write the date/time like 10/28/2026 08:45");
            return;
        }

        boolean ok;
        if (kind.equals("P")) {
            int riderId = readInt("Rider ID: ");
            ok = system.schedulePrivateRide(pickupLocation, pickupTime, dropoffTime,
                                            dropoffLocation, riderId, driverId);
        } else {
            int n = readInt("How many riders? (at least 2): ");
            if (n < 2) {
                System.out.println("Failed: a shared ride needs at least 2 riders.");
                return;
            }
            int[] riderIds = new int[n];
            for (int i = 0; i < n; i++)
                riderIds[i] = readInt("Rider ID " + (i + 1) + ": ");
            ok = system.scheduleSharedRide(pickupLocation, pickupTime, dropoffTime,
                                           dropoffLocation, riderIds, driverId);
        }
        if (ok)
            System.out.println("Ride scheduled.");
        else
            System.out.println("Failed: wrong ID, wrong times, or someone is busy then.");
    }

    // ---------------- reading from the keyboard (always a whole line)

    static String readText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    // Asks again until the user types a whole number.
    static int readInt(String message) {
        int number = 0;
        boolean ok = false;
        while (!ok) {
            String text = readText(message);
            try {
                number = Integer.parseInt(text);   // throws if the text is not a number
                ok = true;
            } catch (NumberFormatException e) {
                System.out.println("Please type a whole number.");
            }
        }
        return number;
    }

    static VehicleType readVehicleType() {
        String text = readText("Vehicle type (SEDAN, LUXURY_SEDAN, SUV, VAN): ");
        text = text.toUpperCase();
        try {
            return VehicleType.valueOf(text);          // the text "SUV" -> VehicleType.SUV
        } catch (IllegalArgumentException e) {
            System.out.println("Unknown vehicle type.");
            return null;
        }
    }
}
