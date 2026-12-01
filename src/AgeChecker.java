import java.util.Scanner;

public class AgeChecker {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		System.out.print("Please enter your age: ");
		int age = in.nextInt();
		System.out.print("Do you hold a current driving license?");
		char license = in.next().charAt(0);
		
		// Do you hold a current driving license?
		
		if ((age > 20) && (license == 'y')) {
			System.out.println("You're an adult and you can rent a car");
		} else {
			System.out.println("You are not an adult, therefore you can not rent a car");
		}
		in.close();
	}

}
