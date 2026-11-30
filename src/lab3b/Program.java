package lab3b;

import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {

//Create an ArrayList to store Vehicles
		ArrayList<Vehicle> vehicles = new ArrayList<>();
		
		//Create three Vehicles
		
		vehicles.add (new Vehicle(0, 1));
		vehicles.add (new Vehicle(0, 2));
		vehicles.add (new Vehicle(0, 3));
		
// Display vehicle details
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
        }
        System.out.println("Total vehicles created: " + Vehicle.getCount());
	}

}
