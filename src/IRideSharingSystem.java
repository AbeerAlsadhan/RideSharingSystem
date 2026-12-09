/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */


/**
 - Interface for the ride-sharing system.
 - It provides operations for managing riders, drivers, and rides,
 - along with methods for checking the system's indexes.
 */
public interface IRideSharingSystem {

	// Load the records from the given CSV file. Returns the number added, or -1 if the file could not be opened.
	int loadRidersFromCSV(String ridersFilePath);

	int loadDriversFromCSV(String driversFilePath);

	// Add rides from the file in the same order they appear.
	int loadRidesFromCSV(String ridesFilePath);

	// ***Riders**

	// Add a rider unless their ID is already in use.
	boolean addRider(IRider rider);

	// Find a rider using their ID. Returns null when there is no match.
	IRider searchRiderById(int riderId);

	// Find riders with the given full name, ordered by ID.
	LinkedList<IRider> searchRidersByName(String fullName);

	// Find riders who live in the specified city, ordered by ID.
	LinkedList<IRider> searchRidersByHomeCity(String homeCity);

	// Return the complete rider list, ordered by ID.
	LinkedList<IRider> getAllRiders();

	// Remove a rider and update any rides and schedules connected to them.
	boolean removeRider(int riderId);

	// *** Drivers ***

	// Add a driver if their ID and vehicle plate are not already registered.
	boolean addDriver(IDriver driver);

	// Find a driver using their ID. Returns null when there is no match.
	IDriver searchDriverById(int driverId);

	// Find drivers with the selected vehicle type, ordered by ID.
	LinkedList<IDriver> searchDriversByVehicleType(VehicleType vehicleType);

	// Return all drivers, ordered by ID.
	LinkedList<IDriver> getAllDrivers();

	// Remove a driver and all rides assigned to them.
	boolean removeDriver(int driverId);

	// *** Rides ***

	// Create a private ride when the rider, driver, and time slot are valid.
	// Returns the new ride ID, or -1 if the ride cannot be scheduled.
	int schedulePrivateRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, int riderId, int driverId);

	// Create a shared ride for at least two different riders.
	// Returns the new ride ID, or -1 if any of the checks fail.
	int scheduleSharedRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, int[] riderIds, int driverId);

	// Cancel a ride and remove its references from the related schedules.
	// Returns false if the ride ID does not exist.
	boolean cancelRide(int rideId);

	// Find rides that start at the given pickup location, ordered by ride ID.
	LinkedList<IRide> searchRidesByPickupLocation(String pickupLocation);

	// Find rides belonging to riders with this name. Each ride appears once.
	LinkedList<IRide> searchRidesByRiderName(String riderName);

	// Get the riders taking part in a shared ride, ordered by rider ID.
	LinkedList<IRider> getSharedRideParticipants(int rideId);

	// Return all rides ordered by pickup location, then by ride ID.
	LinkedList<IRide> getAllRidesAlphabetically();

	// Find rides within the given pickup date and time range.
	LinkedList<IRide> searchRidesByPickupTimeRange(IDateTime from, IDateTime to);

	// Find drivers of the selected type who are free during this time slot.
	LinkedList<IDriver> findAvailableDrivers(ITimeSlot timeSlot, VehicleType vehicleType);

	// ***Tree statistics****

	// Return the number of key comparisons made when searching the rider index.
	int nbKeyCompRiderById(int riderId);

	// Return the number of entries in the selected index.
	int indexSize(IndexName index);

	// Return the height of the selected index.
	int indexHeight(IndexName index);
}