Ride-Sharing System (Linked List Version)

A console ride-sharing system written in Java and built on a hand-written generic linked list. It manages riders, drivers, and both private and shared rides, validates all input, and prevents scheduling conflicts. A menu-driven interface lets the user browse, search, and add data.

Course project: [Data structure / CSC212] · [King Saud University] · [1st / 2026-2027]

Overview

All data is stored in custom linked lists. No java.util collections are used for storage, only Scanner for reading the keyboard and CSV files.

LinkedList<T> and Node<T>: a generic singly linked list with a "current" pointer (findFirst, findNext, last, retrieve, update, insert, remove).
RiderList, DriverList, RideList: the three collections, each built on LinkedList.
RideSharingSystem: the main class. It applies every rule, never prints anything, and returns its answers so that Main can display them.
Main: the menu and all keyboard input.

Every rider and driver keeps a ride history (a linked list of their rides). The system uses it to detect scheduling conflicts and to clean up when someone is removed.

Features
Riders: list all, search by name or home city, add.
Drivers: list all, search by vehicle type, add.
Rides: schedule private rides (one rider) and shared rides (two or more riders).
Search: rides by pickup location or by rider name, and the participants of the shared rides from a pickup location (each rider listed once).
Sorted storage:
Riders are kept sorted by ID.
Rides are kept sorted alphabetically by pickup location.
Cascading removal (in RideSharingSystem):
Removing a rider takes them out of their shared rides, deletes a shared ride that is left with nobody, and deletes their private rides.
Removing a driver deletes all of that driver's rides.
CSV import: load riders, drivers, and rides from files. Invalid lines are skipped.
Menu
===== Ride-Sharing System =====
1.  List all riders
2.  Search for riders by home city
3.  Search for riders by name
4.  Add a rider
5.  List all drivers
6.  Search for drivers by vehicle type
7.  Add a driver
8.  List all rides alphabetically by pickup location
9.  Search for rides by pickup location
10. Search for rides by rider name
11. List the participants of a shared ride by pickup location
12. Add a ride
0.  Exit

On start-up, the program loads riders_100.csv, drivers_30.csv, and rides_40.csv from the working directory, and prints a message if a file can't be opened.

Validation and rules

Input validation

Phone number: exactly 10 digits.
Vehicle plate: 3 uppercase letters followed by 4 digits, for example ABC1234.
Vehicle type: one of SEDAN, LUXURY_SEDAN, SUV, VAN (an enum).
Date and time: MM/DD/YYYY HH:MM, for example 10/28/2026 08:45. The month must be 1 to 12, the day 1 to 31, the hour 0 to 23, and the minute 0 to 59.

Uniqueness

A rider's ID and email must be unique. The email check ignores case.
A driver's ID and vehicle plate must be unique.

Scheduling a private ride

The drop-off time must be after the pickup time.
The rider and the driver must both exist.
The rider and the driver must both be free during the whole time slot.

Scheduling a shared ride

The drop-off time must be after the pickup time.
There must be at least 2 riders.
The driver must exist and be free during the time slot.
Every rider must exist and be free during the time slot.
The same rider can't be listed twice.
The ride is only created after every check passes, so a failed booking changes nothing.

Two time slots overlap when each one starts before the other ends. Ride IDs are assigned automatically, starting at 1 and increasing with each new ride.

CSV formats

Riders (loadRidersFromCSV)

riderId,name,email,phoneNumber,homeCity

Drivers (loadDriversFromCSV)

driverId,name,phoneNumber,vehiclePlate,vehicleType

Rides (loadRidesFromCSV)

rideType,pickupLocation,pickupDateTime,dropoffDateTime,dropoffLocation,driverId,riderIds
rideType is PRIVATE or SHARED.
For a shared ride, riderIds are separated by semicolons, for example 27;15.
Each ride line goes through the same checks as a ride added from the menu.

Each loading method returns true if the file was opened, and false if it was not found.

Project structure
LinkedList.java         generic linked list
Node.java               list node
Person.java             abstract base class (ID, name, phone, ride history)
Rider.java              rider (email, home city)
Driver.java             driver (plate, vehicle type)
VehicleType.java        enum of vehicle types
Ride.java               abstract base class for rides
PrivateRide.java        ride with one rider
SharedRide.java         ride with several riders
DateTime.java           date and time with parsing and comparison
RiderList.java          sorted list of riders
DriverList.java         list of drivers
RideList.java           list of rides, sorted by pickup location
RideSharingSystem.java  rules and operations
Main.java               menu and user input

The code also uses interfaces (IRider, IDriver, IRide, IPrivateRide, ISharedRide, IPerson, IDateTime, and others) so that the classes depend on contracts rather than on each other.

Concepts demonstrated
A custom generic linked list and its traversal patterns
Object-oriented design: abstract classes, inheritance, polymorphism, and interfaces
Input validation with exceptions
Time-overlap detection
Keeping several lists consistent when data is added or removed
Separating logic from user interface: the system returns results, and Main prints them
Limitations

Every search walks through the list from the start, so a lookup takes time proportional to the number of items. This is simple and fine for small data sets, but it slows down as the data grows. The BST version of this project replaces these lists with binary search tree indexes for faster search.

Getting started
Clone the repository:
bash
git clone <your-repo-url>
cd <repo-folder>
Put riders_100.csv, drivers_30.csv, and rides_40.csv in the folder you run the program from.
Compile and run Main from your IDE, or from the command line.
