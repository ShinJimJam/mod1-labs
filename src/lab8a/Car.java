package lab8a;

public class Car {

    private String model;
    private int speed;

    public Car(String model) {
        this.model = model;
        this.speed = 0;
    }

    public String getModel() {
        return model;
    }

    public int getSpeed() {
        return speed;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void getToSixty() {
        speed = 60;
    }

    public void accelerate(int seconds) {
        speed += 5 * seconds;
    }

    public String getDetails() {
        return "Model: " + model + ", Speed: " + speed + " MPH";
    }
}
