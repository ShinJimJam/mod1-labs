package lab10a;

public class Penguin extends Bird implements Swimmable{

    public Penguin(String name) {
        super(name);
    }

    @Override
    public void makeNest() {
        System.out.println(getName() + " makes a nest using stones.");
    }

    @Override
    public void move() {
        System.out.println(getName() + " is waddling along.");
    }

    @Override
    public void swim() {
        System.out.println("Swimming like a Penguin!");
    }
}
