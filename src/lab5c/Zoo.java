package lab5c;

import java.util.HashMap;

public class Zoo {
	
	HashMap<String, Integer> animalMap = null;

	String[] originalAnimals = {"Zebra", "Lion", "Buffalo"};

	String[] newAnimals = {"Zebra", "Gazelle", "Buffalo", "Zebra"};
	
	//Constructor
	public Zoo() {
		animalMap = new HashMap<>();
		
		addAnimals(originalAnimals);
		addAnimals(newAnimals);
		
		displayAnimalData();
	}
	
	public void addAnimals(String[] animals) {
		
		for (String animal : animals) {
			
			if (animalMap.containsKey(animal)) {
				animalMap.put(animal, animalMap.get(animal) + 1);
			} else {
				animalMap.put(animal, 1);
			}
		}
	}
	
	public void displayAnimalData() {

	    for (String animal : animalMap.keySet()) {
	        System.out.println(animal + "\t" + animalMap.get(animal));
	    }
	}
}
