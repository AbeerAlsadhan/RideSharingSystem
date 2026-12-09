
public class SharedRide extends Ride implements ISharedRide {

    IBST<Integer, IRider> riders = new BST<Integer, IRider>();
            
    // constractor
    SharedRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IDriver driver)
    {
        super(  rideId, timeSlot, pickupLocation, dropoffLocation, driver);
    }

    // BIG O O(n) - n number pd particapants 
    // Returns the participants sorted by rider ID.
    @Override
    public LinkedList<IRider> getParticipants()
    {
        return riders.inOrder();
    }

    // BIG O O(insert in BST) 
    // Adds a rider; returns false if already a participant. O(h).
    @Override
    public boolean addParticipant(IRider rider)
    {
        return riders.insert(rider.getId(), rider);
    }

    // BIG O O(removeKey in BST)
    // Removes a rider by ID; returns false if not a participant. O(h).
    @Override
    public boolean removeParticipantById(int riderId)
    {
        return riders.removeKey(riderId);
    }

    // BIG O(1) 
    // Returns true if the ride has no participants.
    @Override
    public boolean isEmpty()
    {
        return riders.empty() ;
    }

    // BIG O O(r) -r number of riders
    // Returns a formatted string describing the ride.
    @Override
    public String toString()
    {
        LinkedList<IRider> partipants = getParticipants();
        String riderIDs = "";
        
        if (! partipants.empty())
        {
            partipants.findFirst();
            while (! partipants.last())
            {
                riderIDs += partipants.retrieve().getId() +";";
                partipants.findNext();
            }
            riderIDs += partipants.retrieve().getId() ;
        }
        
        return  "SHARED," + super.toString() + "," + riderIDs;
    }
    
    // BIG O O(findKey in BST)
    // Checks whether a rider participates in this ride.
    @Override
    public boolean hasRider(int riderId)
    {
        return riders.findKey(riderId);
    }
}
