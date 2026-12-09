/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Driver extends Person implements IDriver {

    private final String vehiclePlate;
    private final VehicleType vehicleType;

    public Driver(int id, String name, String phoneNumber, String vehiclePlate, VehicleType vehicleType) {
        super(id, name, phoneNumber);
        validatePlate(vehiclePlate);
        this.vehiclePlate = vehiclePlate;
        this.vehicleType = vehicleType;
    }

    // Plate format: exactly 3 uppercase letters followed by 4 digits (e.g. ABC1234)
    private static void validatePlate(String plate) {

        if (plate == null || plate.length() != 7) {
            throw new IllegalArgumentException("Vehicle plate must be 3 uppercase letters followed by 4 digits (e.g. ABC1234).");
        }

        for (int i = 0; i < 3; i++) {
            if (!Character.isUpperCase(plate.charAt(i))) {
                throw new IllegalArgumentException("Vehicle plate must start with 3 uppercase letters.");
            }
        }

        for (int i = 3; i < 7; i++) {
            if (!Character.isDigit(plate.charAt(i))) {
                throw new IllegalArgumentException("Vehicle plate must end with 4 digits.");
            }
        }
    }

    @Override
    public String getVehiclePlate() {
        return vehiclePlate;
    }

    @Override
    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public int compareTo(IDriver other) {
        return this.id - other.getId();
    }

    @Override
    public String toString() {
        return "Driver[" + super.toString() + ", Plate: " + vehiclePlate + ", VehicleType: " + vehicleType + "]";
    }
}
    

