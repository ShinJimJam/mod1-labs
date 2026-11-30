package lab3b;

public class Vehicle {
	
//Vehicle Properties	
	int speed;
	int lane; 
	int distanceTravelled;
	
	RegistrationPlate registrationPlate;
	
	private static int count = 0;
	
//Constructor
	public Vehicle(int speed, int lane) {
		
		this.speed = speed;
		this.lane = lane;
		
		registrationPlate = RegistrationPlateFactory.getNextRegistrationPlate();
		
		count++;
	}
	
//Accelerate the Vehicle
	public void accelerate(int amount) {
		
		speed = speed + amount;
		
		if (speed > 200) {
			speed = 200;
		}
		
		distanceTravelled = distanceTravelled + amount;
		
	}
	
	public void brake(int amount) {
		
		speed = speed - amount;
	}
	
	public String getDetails() {
		
		return String.format(
				"Speed: %d, Lane: %d, Distance travelled: %d, Registration: %s", speed, lane, distanceTravelled, registrationPlate.getNumber()
				);
	}
	
	public static int getCount() {
	    return count;
	}

}
