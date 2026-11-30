package lab3b;

public class Vehicle {
	
//Vehicle Properties	
	int speed;
	int lane; 
	int distanceTravelled;
	Driver driver;
	RegistrationPlate registrationPlate;
		
	
	private static int count = 0;
	
//Constructor
	public Vehicle(int speed, int lane, Driver driver) {
		
		this.speed = speed;
		this.lane = lane;
		this.driver = driver;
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
	            "Driver: %s | Team: %s | Speed: %d | Lane: %d | Distance: %d | Registration: %s",
	            driver.getName(),
	            driver.getTeam(),
	            speed,
	            lane,
	            distanceTravelled,
	            registrationPlate.getNumber()
	        );
	}
	
	public static int getCount() {
	    return count;
	}

}
