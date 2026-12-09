
// Main class for running the ride-sharing application.

import java.util.Scanner;

public class Main {

    // Starts the program and handles the user's menu selections.
    
   public static Scanner input = new Scanner (System.in);
   public static IRideSharingSystem rideSharingSystem = new RideSharingSystem();
    
   public static void main(String[] args) {
        // Load the initial data before displaying the menu.
    
      int count = rideSharingSystem.loadRidersFromCSV("riders_100.csv");
      System.out.println("Rider data loaded. Total riders: " + count);
        
      count = rideSharingSystem.loadDriversFromCSV("drivers_30.csv");
      System.out.println("Driver data loaded. Total drivers: " + count);
        
      count = rideSharingSystem.loadRidesFromCSV("rides_40.csv");
      System.out.println("Ride data loaded. Total rides: " + count);
       
      int choice;
      System.out.println("Welcome! You are now using the Ride Sharing System.");
        
      do {
            
         System.out.println("\n\nSelect an action from the menu:");
         System.out.println("    1- List all riders.");
         System.out.println("    2- Search for a rider by ID, and show the number of key comparisons the search made.");
         System.out.println("    3- Search for riders by home city.");
         System.out.println("    4- List all rides alphabetically by pickup location.");
         System.out.println("    5- Show the schedule of a rider or a driver (ask which, then the ID), in time order. Print the rides of the person’s schedule BST, obtained with getSchedule().");
         System.out.println("    6- Show the size, the height, and the smallest possible height log2(n + 1) of each of the nine indexes.");
         System.out.println("    7- Add a rider.");
         System.out.println("    8- List the rides whose pickup time falls in a given range.");
         System.out.println("    9- Find the available drivers of a given vehicle type for a given time slot.");
         System.out.println("    10- Add a ride (ask whether it is private or shared, then prompt accordingly).");
         System.out.println("    11- Cancel a ride (ask for the ride ID).");
         System.out.println("    12- Remove a rider (and cascade to their rides).");
         System.out.println("    0- Exit the program.");
            
         System.out.println("\nYour selection:"); 
         choice = input.nextInt();
         input.nextLine();
            
         switch (choice)
         {
            case 1: // Display the riders currently stored in the system.
               {
                  if (rideSharingSystem.getAllRiders() != null 
                            && rideSharingSystem.getAllRiders().getSize() != 0 )
                     rideSharingSystem.getAllRiders().printList();
                  else
                     System.out.println("No matching records were found.");
               }
               break;
            case 2: // Look up a rider using their ID and report the comparisons performed.
               {
                  System.out.println("Enter the rider ID:");
                  int uniqueID = input.nextInt();
               
                  IRider rider = rideSharingSystem.searchRiderById(uniqueID);
                  if (rider == null)
                     System.out.println("No rider exists with that ID.");
                  else
                  {
                     System.out.println(rider);
                  }
                  int comp = rideSharingSystem.nbKeyCompRiderById(uniqueID);
                  System.out.println("Key comparisons for rider ID (" + uniqueID + "): " + comp);
                       
               }
               break;
                
            case 3: // Display riders who belong to the requested city.
               {
                  System.out.println("Enter the rider's home city:");
                    
                  String homeCity = input.nextLine();
                    
                  if (rideSharingSystem.searchRidersByHomeCity(homeCity) != null 
                            && rideSharingSystem.searchRidersByHomeCity(homeCity).getSize() != 0)
                     rideSharingSystem.searchRidersByHomeCity(homeCity).printList();
                  else
                     System.out.println("No matching records were found.");
               }
               break;
             
            case 4: // Show rides sorted by their pickup locations.
               {
                  if (rideSharingSystem.getAllRidesAlphabetically() != null &&
                            rideSharingSystem.getAllRidesAlphabetically().getSize() != 0)
                     rideSharingSystem.getAllRidesAlphabetically().printList();
                  else
                     System.out.println("No matching records were found.");
               }
               break;
                
            case 5: // Retrieve the selected rider's or driver's schedule and display it in time order.
               {
                  System.out.println("View schedule for a driver (D) or rider (R):");
                  char ch;
                  ch = input.next().charAt(0);
                    
                  System.out.println("Enter the ID:");
                  int uniqueID = input.nextInt();
               
                  if ( ch == 'd' || ch == 'D')
                     if ( rideSharingSystem.searchDriverById(uniqueID) == null )
                        System.out.println("No matching driver or rider was found.");
                     else if ( rideSharingSystem.searchDriverById(uniqueID).getSchedule().empty() )
                        System.out.println("No rides found in this schedule.");
                     else
                        rideSharingSystem.searchDriverById(uniqueID).getSchedule().inOrder().printList();
                  else
                     if ( rideSharingSystem.searchRiderById(uniqueID) == null )
                        System.out.println("No matching driver or rider was found.");
                     else if ( rideSharingSystem.searchRiderById(uniqueID).getSchedule().empty() )
                        System.out.println("No rides found in this schedule.");
                     else
                        rideSharingSystem.searchRiderById(uniqueID).getSchedule().inOrder().printList();
               }
               break;    
                
            case 6: // Print the size and height details for every index.
               {
               
                  for (IndexName myVar : IndexName.values())
                  {
                     System.out.println(myVar.name() + " | Size: " + rideSharingSystem.indexSize(myVar));
                     System.out.println(myVar.name() + " | Height: " + rideSharingSystem.indexHeight(myVar));
                    
                        // Calculate the minimum height a balanced tree could have.
                     int smallest = 0;
                     int capicity = 0;
                     while ( capicity < rideSharingSystem.indexSize(myVar))
                     {
                        smallest ++;
                        capicity = capicity * 2 + 1;
                     }
                     System.out.println(" | Minimum possible height: " + smallest);
                  }
               }
               break;
                
            case 7: // Collect the new rider's details and add them to the system.
               {
                  System.out.println("Enter the rider ID:");
                  int uniqueID = input.nextInt();
                  input.nextLine();
                    
                  System.out.println("Enter the rider's name:");
                  String name = input.nextLine();
               
                  System.out.println("Enter the rider's phone number:");
                  String phonenumber = input.nextLine();
               
                  System.out.println("Enter the rider's email address:");
                  String email = input.nextLine();
                     
                  System.out.println("Enter the rider's home city:");
                  String homecity = input.nextLine();
               
                  if (( rideSharingSystem.searchRiderById(uniqueID) != null) )
                     System.out.println("A rider with this ID is already registered: " + uniqueID );
                  else
                  {
                    
                     try{
                        IRider rider = new Rider( uniqueID, name, email, phonenumber , homecity); 
                     
                        if (rideSharingSystem.addRider(rider) == false)
                           System.out.println("The rider could not be added." );
                        else
                           System.out.println("Rider added successfully.");
                     }
                     catch( IllegalArgumentException e)
                     {
                        System.out.println(e.getMessage());
                     }
                  }
               }
               break;
                
            case 8: // Find rides scheduled within the entered pickup-time interval.
               {
                  try{
                     System.out.println("Enter the pickup-time range.");
                     System.out.println("Start time (MM/DD/YYYY HH:MM):");
                     String d = input.nextLine();
                     IDateTime pickupDateTime = new DateTime (d.trim());
                    
                     System.out.println("End time (MM/DD/YYYY HH:MM):");
                     d = input.nextLine();
                     IDateTime dropOffDateTime = new DateTime (d.trim());
                    
                     LinkedList <IRide> ridesInRange = rideSharingSystem.searchRidesByPickupTimeRange(pickupDateTime, dropOffDateTime);
                     if ( ridesInRange != null && ridesInRange.getSize() != 0)
                        ridesInRange.printList();
                     else
                        System.out.println("No matching records were found.");
                  }
                  catch (Exception e) {
                     System.out.println("Invalid date/time. Use MM/DD/YYYY HH:MM.");
                  }
               }
               break;
                
            case 9: // Search for drivers matching the vehicle type and time slot.
               {
                  try {
                     System.out.println("Enter vehicle type (SEDAN, LUXURY_SEDAN, SUV, VAN):");
                     String value = input.nextLine();
                    
                     VehicleType vehicleType = VehicleType.valueOf(value.trim().toUpperCase());
                    
                     System.out.println("Enter pickup date and time (MM/DD/YYYY HH:MM):");
                     IDateTime pickupDateTime = new DateTime (  input.nextLine());
                    
                     System.out.println("Enter drop-off date and time (MM/DD/YYYY HH:MM):");
                     IDateTime dropOffDateTime = new DateTime (  input.nextLine());
                  
                     ITimeSlot timeslot = new TimeSlot (pickupDateTime, dropOffDateTime);
                  
                     LinkedList <IDriver> driversAvailable = rideSharingSystem.findAvailableDrivers(timeslot, vehicleType);
                     if ( driversAvailable != null && driversAvailable.getSize() != 0)
                        driversAvailable.printList();
                     else
                        System.out.println("No matching records were found.");
                    
                  }
                  catch (Exception e) {
                     System.out.println("Invalid input: check the vehicle type and the date/time format.");
                  }
               }
               break;
         
            case 10: // Create either a shared ride or a private ride based on the selected option.
               {
                  System.out.println("Choose shared ride (S) or private ride (P):");
                  char ch = input.next().charAt(0);
                  input.nextLine();
               
               
                  try {
                     System.out.println("Enter pickup date and time (MM/DD/YYYY HH:MM):");
                     IDateTime pickupDateTime = new DateTime (  input.nextLine());
                    
                     System.out.println("Enter the pickup location:");
                     String pickupLocation = input.nextLine();
                  
                     System.out.println("Enter drop-off date and time (MM/DD/YYYY HH:MM):");
                     IDateTime dropOffDateTime = new DateTime (  input.nextLine());
                    
                     System.out.println("Enter the drop-off location:");
                     String dropOffLocation = input.nextLine();
                    
                    
                     ITimeSlot timeSlot = new TimeSlot (pickupDateTime, dropOffDateTime);
                  
                     System.out.println("Enter the driver's ID:");
                     int driverId = input.nextInt();
                     input.nextLine();
                  
                     if ( ch == 'S' || ch =='s')
                     {
                        System.out.println("Enter rider IDs separated by semicolons (;):");
                        String ids =  input.nextLine();
                     
                        String [] riderIDs_s =  ids.trim().split(";");
                        int [] riderIDs = new int[riderIDs_s.length];
                        for ( int i = 0 ; i < riderIDs_s.length ; i++ )
                        {
                           riderIDs [ i ]  = Integer.parseInt( riderIDs_s[i]);
                        }
                        int rideID = rideSharingSystem.scheduleSharedRide(pickupLocation, dropOffLocation, timeSlot, riderIDs, driverId);
                        if ( rideID == -1)
                           System.out.println("Unable to schedule the shared ride.");
                        else
                           System.out.println("Shared ride (" + rideID + ") was scheduled successfully.");
                     }
                     else
                     { // Handle the private-ride option.
                     
                        System.out.println("Enter the rider ID:" );
                        int riderId =  input.nextInt();
                     
                        int rideID = rideSharingSystem.schedulePrivateRide(pickupLocation, dropOffLocation, timeSlot, riderId, driverId);
                        if ( rideID == -1)
                           System.out.println("Unable to schedule the private ride.");
                        else
                           System.out.println("Private ride (" + rideID + ") was scheduled successfully.");
                     }
                  }
                  catch (java.util.InputMismatchException e)
                  {
                     input.nextLine();   // discard the invalid number left in the buffer
                     System.out.println("Invalid ID: please enter a number.");
                  }
                  catch (Exception e)
                  {
                     System.out.println("Invalid input: check the date/time format (MM/DD/YYYY HH:MM), that drop-off is after pickup, and that rider IDs are numbers.");
                  }
               }
               break;
                
            case 11: // Cancel the ride identified by the entered ID.
               {
                  System.out.println("Enter the ride ID:");
                  int uniqueID = input.nextInt();
                    
                  if (rideSharingSystem.cancelRide(uniqueID))
                     System.out.println("The ride was cancelled successfully.");
                  else
                     System.out.println("The ride could not be cancelled. Check the ride ID and try again.");
               }
               break;
         
            case 12:// Remove the rider and any rides associated with them.
               {
                  System.out.println("Enter the rider ID:");
                  int uniqueID = input.nextInt();
                    
                  if (rideSharingSystem.removeRider(uniqueID))
                     System.out.println("The rider and their associated rides were removed successfully.");
                  else
                     System.out.println("The rider could not be removed. Check the rider ID and try again.");
               }
               break;
                
            case 0:
               System.out.println("Thank you for using the Ride Sharing System. Goodbye!");    
               break;
         
            default:
               System.out.println("Invalid selection. Please choose a valid menu option.");
         }
      }while ( choice != 0);
        
   }
    
}
