package lab9;

public class Fish extends Animal {

    public Fish(String name) {
        super(name);
        setAnimalType(AnimalType.Fish);
    }

    public void swim() {
        System.out.println(getName() + " is swimming.");
    }
}
