/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

abstract class Ride implements IRide {
    
    private final int RideId;
    private final ITimeSlot timeSlot;
    private String pickupLocation;
    private String dropOffLocation;
    private IDriver Driver;        
    
    //constractor
    public Ride( int rideId, ITimeSlot timeSlot ,String pickuplocation, String dropOfflocation , IDriver driver)
    {
       this.RideId = rideId ;
       this.timeSlot = timeSlot;
       this.pickupLocation = pickuplocation;
       this.dropOffLocation = dropOfflocation;
       this.Driver = driver;
    }
    
    // Returns the unique internal ride ID.
    @Override
    public int getRideId()
    {
        return RideId;
    }

    // Returns the pickup location of the ride.
    @Override
    public String getPickupLocation()
    {
        return pickupLocation;
    }

    // Sets the pickup location of the ride.
    @Override
    public ITimeSlot getTimeSlot(){
        return timeSlot;
    }


    // Returns the drop-off location of the ride.
    @Override
    public String getDropoffLocation()
    {
        return this.dropOffLocation;
    }



    // Returns the driver assigned to this ride.
    @Override
    public IDriver getDriver()
    {
        return Driver;
    }

    // Checks whether a rider participates in this ride.
    @Override
    public abstract boolean hasRider(int riderId);
    
    // Returns a formatted string describing the ride.
    @Override
    public String toString()
    {
     return RideId + ", " + pickupLocation + "," + timeSlot.getStart().format() + "," + dropOffLocation + "," + timeSlot.getEnd().format() + "," + Driver.getId();
    }

    // Compares rides alphabetically by pickup location.
    @Override
    public int compareTo(IRide other)
    {
        return (RideId-other.getRideId());
    }
}
    
