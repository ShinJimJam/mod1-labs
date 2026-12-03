package lab10a;

import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {

        ArrayList<Animal> animals = new ArrayList<>();

        animals.add(new Duck("Donald"));
        animals.add(new Penguin("Pingu"));
        animals.add(new Fish("Nemo"));

        for (Animal animal : animals) {
            System.out.println("Name: " + animal.getName());
            System.out.println("Type: " + animal.getAnimalType());

            if (animal instanceof Bird) {
                Bird bird = (Bird) animal;
                bird.makeNest();
            }

            if (animal instanceof Flyable) {
                Flyable flyingAnimal = (Flyable) animal;
                flyingAnimal.fly();
            }

            if (animal instanceof Swimmable) {
                Swimmable swimmingAnimal = (Swimmable) animal;
                swimmingAnimal.swim();
            }
        }
    }
}