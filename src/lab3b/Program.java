package lab3b;

import java.util.ArrayList;
import java.util.Random;

public class Program {

	public static void main(String[] args) {

//Create an ArrayList to store Vehicles
		ArrayList<Vehicle> vehicles = new ArrayList<>();
		
		//Create three Vehicles
		
		Driver driver1 = new Driver("Lewis Hamilton", "Ferrari");
		Driver driver2 = new Driver("Lando Norris", "McLaren");
		Driver driver3 = new Driver("Max Verstappen", "Red Bull");
		
		vehicles.add(new Vehicle(0, 1, driver1));
		vehicles.add(new Vehicle(0, 2, driver2));
		vehicles.add(new Vehicle(0, 3, driver3));
		
// Display vehicle details
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
        }
        System.out.println("Total vehicles created: " + Vehicle.getCount());
        
        
// Create Random object
        Random rand = new Random();

// Race vehicles
        while (vehicles.get(0).distanceTravelled <= 1000
                && vehicles.get(1).distanceTravelled <= 1000
                && vehicles.get(2).distanceTravelled <= 1000) {

            for (Vehicle vehicle : vehicles) {
                int n = rand.nextInt(10) + 1;
                vehicle.accelerate(n);
                
                System.out.println(vehicle.getDetails());
                
                if (vehicle.distanceTravelled > 1000) {

                    System.out.println("\n🏆 WE HAVE A WINNER! 🏆");
                    System.out.println(vehicle.getDetails());

                    break;
                }
            }
        }
	}
}