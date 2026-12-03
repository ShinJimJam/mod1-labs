package lab10a;

public abstract class Bird extends Animal {

    public Bird(String name) {
        super(name);
        setAnimalType(AnimalType.Bird);
    }

    public abstract void makeNest();
}
