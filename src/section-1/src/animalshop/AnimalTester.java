package animalshop;

public class AnimalTester {

	public static void main(String[] args) {
		Dog dog1 = new Dog("Ace", "Beagle", 45.6, "brown");
		Dog dog2 = new Dog("Bailey", "Boerboel", "arf-arf", 80.2, "grey");

		Fish fish = new Fish("Goldfish", "sweet", "yellow");

		displayDogInformation(dog1);
		displayDogInformation(dog2);
		displayFishInformation(fish);
	}
	
	public static void displayDogInformation(Dog d) {
		System.out.printf("Dog name:    %s\n", d.getName());
		System.out.printf("Dog breed:   %s\n", d.getBreed());
		System.out.print("Bark noise:  ");
		d.bark();
		System.out.printf("Dog weight:  %s\n", d.getWeight());
		System.out.printf("Dog colour:  %s\n\n", d.getColour());
	}
	
	public static void displayFishInformation(Fish f) {
		System.out.printf("Fish breed:   %s\n", f.getBreed());
		System.out.printf("Water type:   %s\n", f.getWaterType());
		System.out.printf("Fish colour:  %s\n\n", f.getColour());
	}

}
