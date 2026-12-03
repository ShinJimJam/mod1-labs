package lab10a;

public class Fish extends Animal implements Swimmable {

    public Fish(String name) {
        super(name);
        setAnimalType(AnimalType.Fish);
    }

    @Override
    public void move() {
        System.out.println(getName() + " is moving through the water.");
    }

    public void swim() {
        System.out.println(getName() + " is swimming like a Fish!");
    }
}