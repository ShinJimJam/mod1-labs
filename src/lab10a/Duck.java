package lab10a;

public class Duck extends Bird implements Flyable {

    public Duck(String name) {
        super(name);
    }

    @Override
    public void makeNest() {
        System.out.println(getName() + " makes a nest near the water.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " is waddling along.");
    }
    @Override
    public void fly() {
        System.out.println("Flying like a Duck!");
    }
}
