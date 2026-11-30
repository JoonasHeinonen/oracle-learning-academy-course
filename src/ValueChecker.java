import java.util.Scanner;

/**
 * Conditional Statement Task 2.
 */
public class ValueChecker {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = in.nextInt();
		
		do {
			if (num == 7) {
				System.out.println("That's lucky!");
			} else if (num == 13) {
				System.out.println("That's unlucky!");
			} else {
				System.out.println("That number is neither lucky nor unlucky!");
			}
			num = in.nextInt();
		} while(num != 0);
		in.close();
	}

}
