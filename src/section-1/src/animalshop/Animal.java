package animalshop;

public class Animal {

	private String breed, colour;
	
	public Animal(String breed, String colour) {
		this.breed = breed;
		this.colour = colour;
	}
	
	public String getBreed() {
		return breed;
	}

	public void setBreed(String b) {
		this.breed = b;
	}
	
	public String getColour() {
		return colour;
	}

	public void setColour(String c) {
		this.colour = colour;
	}
}
