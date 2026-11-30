import java.util.Scanner;

/**
 * Array Task.
 */
public class UniqueNums {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);

		int number, numValues = 0;
		int[] numbers = new int[5];
		boolean valid = true;
		
		while (numValues < numbers.length) {
			do {
				valid = true;
				System.out.println("Please enter a unique number:");
				number = in.nextInt();
				for (int i = 0; i < numValues; i++) {
					if (number == numbers[i]) {
						System.out.println("Number is already in the array.");
						valid = false;
						break;
					}
				}
			} while (!valid);
			numbers[numValues] = number;
			numValues++;
		}
		in.close();
		for (int numV: numbers)
			System.out.println("Number Value: " + numV);
	}

}
