package com.mycompany.project1;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;


public class RideSharingSystem {


    private RiderList riders;
    private DriverList drivers;
    private RideList rides;

public RideSharingSystem(){
  riders=new RiderList();
  drivers=new DriverList();
  rides=new RideList();
}
//file1
// Reads riders from a CSV file and adds them to the system.
// Skips invalid lines.
public boolean loadRidersFromCSV(String ridersFilePath){
    try{
        Scanner file = new Scanner(new File(ridersFilePath));
         while (file.hasNextLine()) {
            String[] f = file.nextLine().split(",");

            try {
                addRider(new Rider(Integer.parseInt(f[0]),
                        f[1], f[2], f[3], f[4]));
            } catch (Exception e) {
                // Skip invalid line
            }
        }

        file.close();
        return true;

    } catch (FileNotFoundException e) {
        return false;
    }
    }
//file2
// Reads drivers from a CSV file and adds them to the system.
// Skips invalid lines.
public boolean loadDriversFromCSV(String driversFilePath) {
        try {
            Scanner file = new Scanner(new File(driversFilePath));
            while (file.hasNextLine()) {
                String[] f = file.nextLine().split(",");
                try {
                    VehicleType type = VehicleType.valueOf(f[4]);
                    addDriver(new Driver(Integer.parseInt(f[0]), f[1], f[2], f[3], type));
                } catch (Exception e) {
                    // Skip invalid line
                }
            }
            file.close();
            return true;
        } catch (FileNotFoundException e) {
            return false;
        }
    }
    //file3
    // Reads rides from a CSV file and adds them to the system.
    // Skips invalid lines.
    public boolean loadRidesFromCSV(String ridesFilePath) {
        try {
            Scanner file = new Scanner(new File(ridesFilePath));

            while (file.hasNextLine()) {
                String[] f = file.nextLine().split(",");

                try {
                    IDateTime pickupTime = DateTime.parse(f[2]);
                    IDateTime dropoffTime = DateTime.parse(f[3]);
                    int driverId = Integer.parseInt(f[5]);
                    String[] ids = f[6].split(";");

                    if (f[0].equals("PRIVATE")) {
                        int riderId = Integer.parseInt(ids[0]);

                        schedulePrivateRide(f[1], pickupTime, dropoffTime,
                                f[4], riderId, driverId);
                    } else {
                        int[] riderIds = new int[ids.length];

                        for (int i = 0; i < ids.length; i++) {
                            riderIds[i] = Integer.parseInt(ids[i]);
                        }

                        scheduleSharedRide(f[1], pickupTime, dropoffTime,
                                f[4], riderIds, driverId);
                    }

                } catch (Exception e) {
                    // Skip invalid line
                }
            }

            file.close();
            return true;

        } catch (FileNotFoundException e) {
            return false;
        }
    }

     // Adds a rider if the email and ID are not already used.
     public boolean addRider(IRider rider){
        if(rider==null)
            return false;
        if(riders.findByEmail(rider.getEmail())!=null)//RULE the email is uniques
            return false;
        return riders.add(rider);
     }

 // Adds a driver if the plate and ID are not already used.
 public boolean addDriver(IDriver driver){
    if(driver==null)
        return false;
    if(drivers.findByVehiclePlate(driver.getVehiclePlate())!=null)
        return false;
    return drivers.add(driver);
 }

 
    // Searches for a rider by ID.
    public IRider searchRiderById(int riderId) {
        return riders.findById(riderId);
    }

    // Searches for a rider by email.
    public IRider searchRiderByEmail(String email) {
        return riders.findByEmail(email);
    }

    // Finds all riders with the given name.
    public LinkedList<IRider> searchRidersByName(String fullName) {
        return riders.findByName(fullName);
    }

    // Finds all riders from a specific city.
    public LinkedList<IRider> searchRidersByHomeCity(String homeCity) {
        return riders.findByHomeCity(homeCity);
    }

    // Returns all riders.
    public LinkedList<IRider> getAllRiders() {
        return riders.getAll();
    }

    // Searches for a driver by ID.
    public IDriver searchDriverById(int driverId) {
        return drivers.findById(driverId);
    }

    // Searches for a driver by vehicle plate.
    public IDriver searchDriverByVehiclePlate(String vehiclePlate) {
        return drivers.findByVehiclePlate(vehiclePlate);
    }

    // Finds drivers with the given vehicle type.
    public LinkedList<IDriver> searchDriversByVehicleType(VehicleType vehicleType) {
        return drivers.findByVehicleType(vehicleType);
    }

    // Returns all drivers.
    public LinkedList<IDriver> getAllDrivers() {
        return drivers.getAll();
    }

    // Finds rides by pickup location.
    public LinkedList<IRide> searchRidesByPickupLocation(String pickupLocation) {
        return rides.findByPickupLocation(pickupLocation);
    }

    // Finds rides by rider name.
    public LinkedList<IRide> searchRidesByRiderName(String riderName) {
        return rides.findByRiderName(riderName);
    }

    // Returns all rides sorted alphabetically.
    public LinkedList<IRide> getAllRidesAlphabetically() {
        return rides.getAllAlphabetically();
    }

     // Returns the riders of shared rides from a given pickup location.
    // Each rider is added only once.
    public LinkedList<IRider> getSharedRideParticipants(String pickupLocation) {
        LinkedList<IRider> result = new LinkedList<IRider>();
        LinkedList<IRide> found = rides.findByPickupLocation(pickupLocation);

        if (found.empty())
            return result;

        found.findFirst();
        while (!found.last()) {
            copyRiders(found.retrieve(), result);
            found.findNext();
        }

        copyRiders(found.retrieve(), result);

        return result;
    }

        // Schedules a private ride if all rules are satisfied.
    public boolean schedulePrivateRide(String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime, String dropoffLocation,int riderId, int driverId) {

        //RULL:Drop-off must be after pickup.
        if (pickupTime.compareTo(dropoffTime) >= 0)
            return false;

        IRider rider = riders.findById(riderId);
        IDriver driver = drivers.findById(driverId);

        //RULL:Rider and driver must exist.
        if (rider == null || driver == null)
            return false;

        //RULL:Rider must be available.
        if (hasConflict(rider, pickupTime, dropoffTime))
            return false;

        //RULL:Driver must be available.
        if (hasConflict(driver, pickupTime, dropoffTime))
            return false;

        //Create the ride and save it in all three lists.
        IRide ride = new PrivateRide(pickupLocation, pickupTime, dropoffTime, dropoffLocation, driver, rider);

        rides.addRide(ride);
        rider.getRideHistory().insert(ride);
        driver.getRideHistory().insert(ride);

        return true;
    }

    // Schedules a shared ride if all rules are satisfied.
    public boolean scheduleSharedRide(String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime, String dropoffLocation, int[] riderIds, int driverId) {

        //RULL:Drop-off must be after pickup.
        if (pickupTime.compareTo(dropoffTime) >= 0)
            return false;

        //RULL: A shared ride needs at least 2 riders.
        if (riderIds.length < 2)
            return false;

        IDriver driver = drivers.findById(driverId);

        //RULL: Driver must exist and be available.
        if (driver == null || hasConflict(driver, pickupTime, dropoffTime))
            return false;

        IRider[] list = new IRider[riderIds.length];

        for (int i = 0; i < riderIds.length; i++) {
            list[i] = riders.findById(riderIds[i]);

            //RULL: Every rider must exist and be available.
            if (list[i] == null || hasConflict(list[i], pickupTime, dropoffTime))
                return false;

            //RULL: No rider can be added twice.
            for (int j = 0; j < i; j++)
                if (riderIds[j] == riderIds[i])
                    return false;
        }

        // Create the ride after all checks pass.
        SharedRide ride = new SharedRide(pickupLocation, pickupTime, dropoffTime, dropoffLocation, driver);

        for (int i = 0; i < list.length; i++) {
            ride.addParticipant(list[i]);
            list[i].getRideHistory().insert(ride);
        }

        rides.addRide(ride);
        driver.getRideHistory().insert(ride);

        return true;
    }

      // Removes a rider and updates all related rides.
    public boolean removeRider(int riderId) {

        //RULE: Rider must exist.
        IRider rider = riders.findById(riderId);
        if (rider == null)
            return false;

        LinkedList<IRide> h = rider.getRideHistory();

        // Process all rides of this rider.
        while (!h.empty()) {
            h.findFirst();
            IRide ride = h.retrieve();

            if (ride instanceof ISharedRide) {
                ISharedRide shared = (ISharedRide) ride;

                // Remove the rider from the shared ride.
                shared.removeParticipantById(riderId);
                removeFromHistory(rider, ride);

                //RULE: Delete the shared ride if no riders remain.
                if (shared.isEmpty())
                    deleteRide(ride);

            } else {
                // Delete the private ride.
                deleteRide(ride);
            }
        }

        // Remove the rider from the system.
        return riders.removeById(riderId);
    }

    // Removes a driver and all related rides.
    public boolean removeDriver(int driverId) {

        // Driver must exist.
        IDriver driver = drivers.findById(driverId);
        if (driver == null)
            return false;

        LinkedList<IRide> h = driver.getRideHistory();

        // Delete all rides of this driver.
        while (!h.empty()) {
            h.findFirst();
            deleteRide(h.retrieve());
        }

        // Remove the driver from the system.
        return drivers.removeById(driverId);
    }

    // Checks if a person has a ride that conflicts with the given time.
    private boolean hasConflict(IPerson person, IDateTime pickup, IDateTime dropoff) {

        LinkedList<IRide> h = person.getRideHistory();

        //RULE: No rides means no conflict.
        if (h.empty())
            return false;

        h.findFirst();

        // Check all rides except the last one.
        while (!h.last()) {
            if (overlaps(h.retrieve(), pickup, dropoff))
                return true;

            h.findNext();
        }

        // Check the last ride.
        return overlaps(h.retrieve(), pickup, dropoff);
    }

     // Checks if two rides overlap in time.
    private boolean overlaps(IRide ride, IDateTime pickup, IDateTime dropoff) {
        return pickup.compareTo(ride.getDropoffTime()) < 0 && ride.getPickupTime().compareTo(dropoff) < 0;
    }

      // Deletes a ride from the system and all related histories.
    private void deleteRide(IRide ride) {

        // Remove the ride from the system.
        rides.removeRideById(ride.getRideId());

        // Remove the ride from the driver's history.
        removeFromHistory(ride.getDriver(), ride);

        if (ride instanceof IPrivateRide) {
            IPrivateRide privateRide = (IPrivateRide) ride;

            // Remove the ride from the private rider's history.
            removeFromHistory(privateRide.getRider(), ride);

        } else {
            ISharedRide sharedRide = (ISharedRide) ride;
            LinkedList<IRider> list = sharedRide.getParticipants();

            // Remove the ride from all participants' histories.
            if (!list.empty()) {
                list.findFirst();

                while (!list.last()) {
                    removeFromHistory(list.retrieve(), ride);
                    list.findNext();
                }

                // Check the last rider.
                removeFromHistory(list.retrieve(), ride);
            }
        }
    }

     // Removes a ride from a person's history.
    private void removeFromHistory(IPerson person, IRide ride) {

        LinkedList<IRide> h = person.getRideHistory();

        // Stop if the history is empty.
        if (h.empty())
            return;

       // Search for the ride in the history.
        h.findFirst();
        while (!h.last()) {
            if (h.retrieve().getRideId() == ride.getRideId()) {
                h.remove();
                return;
            }
            h.findNext();
        }

        // Check the last ride.
        if (h.retrieve().getRideId() == ride.getRideId())
            h.remove();
    }

     // Copies shared ride participants without duplicates.
    private void copyRiders(IRide ride, LinkedList<IRider> result) {

        // Only shared rides have participants to copy.
        if (!(ride instanceof ISharedRide))
            return;

        ISharedRide sharedRide = (ISharedRide) ride;
        LinkedList<IRider> list = sharedRide.getParticipants();

        // Stop if there are no participants.
        if (list.empty())
            return;
        // Add participants without duplicates.
        list.findFirst();
        while (!list.last()) {
            addIfNew(result, list.retrieve());
            list.findNext();
        }

        // Check the last participant.
        addIfNew(result, list.retrieve());
    }

    // Adds a rider if the ID is not already in the list.
    private void addIfNew(LinkedList<IRider> list, IRider rider) {

        // Check for duplicate riders.
        if (!list.empty()) {
            list.findFirst();
            while (!list.last()) {
                if (list.retrieve().getId() == rider.getId())
                    return;

                list.findNext();
            }

            // Check the last rider.
            if (list.retrieve().getId() == rider.getId())
                return;
        }

        // Add the rider at the end.
        list.insert(rider);
    }
}////end of the classs