package animalshop;

/**
 * Object Classes and Instance Fields Task.
 */
public class Dog extends Animal {
	
	private String name;
	private String barkNoise = "woof";
	private double weight;
	
	public Dog(String n, String breed, double w, String colour) {
		super(breed, colour);
		this.name = n;
		this.weight = w;
	}

	public Dog(String n, String breed, String bNoise, double w, String colour) {
		super(breed, colour);
		this.name = n;
		barkNoise = bNoise;
		this.weight = w;
	}
	
	public void bark() {
		System.out.println(barkNoise);
	}
	
	/**
	 * Overload method for the bark method.
	 *
	 * @param barkNoise
	 *   The bark noise to be displayed.
	 */
	public void bark(String barkNoise) {
		System.out.println(barkNoise);
	}

	public String getName() {
		return name;
	}

	public void setName(String n) {
		this.name = n;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double w) {
		this.weight = w;
	}

}
