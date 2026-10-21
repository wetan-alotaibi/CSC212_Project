package com.mycompany.project1;

public class Driver extends Person implements IDriver {
    private String vehiclePlate;
    private VehicleType vehicleType;

    public Driver(int driverid, String name, String phoneNumber,
                  String vehiclePlate, VehicleType vehicleType) {
        super(driverid, name, phoneNumber);
        setVehiclePlate(vehiclePlate);   // validates the format
        this.vehicleType = vehicleType;
    }

    public String getVehiclePlate() { return vehiclePlate; }

    // exactly 3 uppercase letters followed by 4 digits, e.g. ABC1234
    public void setVehiclePlate(String vehiclePlate) {
        if (vehiclePlate == null || vehiclePlate.length() != 7)
            throw new IllegalArgumentException("Plate must be 3 uppercase letters + 4 digits");
        for (int i = 0; i < 3; i++) {
            char c = vehiclePlate.charAt(i);
            if (c < 'A' || c > 'Z')
                throw new IllegalArgumentException("Plate must start with 3 uppercase letters");
        }
        for (int i = 3; i < 7; i++) {
            char c = vehiclePlate.charAt(i);
            if (c < '0' || c > '9')
                throw new IllegalArgumentException("Plate must end with 4 digits");
        }
        this.vehiclePlate = vehiclePlate;
    }

    public VehicleType getVehicleType() { return vehicleType; }

    public void setVehicleType(VehicleType vehicleType) { this.vehicleType = vehicleType; }

    @Override
    public int compareTo(IDriver other) {
        return getId()- other.getId();
    }

    @Override
    public String toString() {
        return "Driver " + super.toString() + ", Plate: " + vehiclePlate + ", Vehicle: " + vehicleType;
    }
}
