/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class PrivateRide extends Ride implements IPrivateRide {

    IRider rider;

    // constructor
    public PrivateRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IRider rider, IDriver driver)
    {    super(  rideId, timeSlot, pickupLocation, dropoffLocation, driver);
        this.rider = rider ;
    }
    
    // BIG O O(1)
    // Returns the rider assigned to this private ride.
    @Override
    public IRider getRider()
    {
        return rider;
    }
    
    // BIG O O(1)
    // Returns a formatted string describing the ride.
    @Override
    public String toString()
    {
        return  "PRIVATE," + super.toString() + "," + this.getRider().getId();
    }

    // BIG O O(1)
    // Checks whether a rider participates in this ride.
    @Override
    public boolean hasRider(int riderId)
    {
        if (rider != null && rider.getId() == riderId)
            return true;
        return false;
    }
}
    

