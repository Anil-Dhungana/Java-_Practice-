//Anil Dhungana Student Id- 116292
import java.util.ArrayList;
  public class Q11_VehicleFleet {
        public static void main(String[] args) {
            // Initialize an ArrayList capable of holding any object that "is-a" Vehicle
            ArrayList<Q11_Vehicle> fleet = new ArrayList<>();

            // Add both Bike and Bus objects to the same list
            fleet.add(new Q11_Bike("Mountain Eco-Bike"));
            fleet.add(new Q11_Bus("City Tour Shuttle", 20)); // 20 seats
            fleet.add(new Q11_Bike("Urban Cruiser Electric Bike"));
            fleet.add(new Q11_Bus("Cross-Country Coach", 50)); // 50 seats

            //printing the header for the output
            System.out.println("----- Processing Fleet Rental Processing -----");

            // The polymorphic loop processing the dynamic subclass behaviors
            for (Q11_Vehicle v : fleet) {
                System.out.println("\nVehicle: " + v.getName());
                System.out.println("Rental Fee: $" + v.calculateFee());
            }
        }
    }
