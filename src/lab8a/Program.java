package lab8a;

import java.util.ArrayList;

public class Program {
    public static void main(String[] args) {

        ArrayList<Car> cars = new ArrayList<>();

        cars.add(new Car("Ford Focus"));
        cars.add(new RacingCar("Porsche 911", "Lewis", 2));
        cars.add(new Car("BMW 3 Series"));

        processCars(cars);
    }

    public static void processCars(ArrayList<Car> cars) {
        for (Car car : cars) {
            car.getToSixty();
            car.accelerate(2);

            System.out.println(car.getDetails());

            if (car instanceof RacingCar) {
                RacingCar racingCar = (RacingCar) car;
                System.out.println("Driver: " + racingCar.getDriver());
            }
        }

    }
    
}
