import java.util.Scanner;

public class InputVariables {

	public static void main(String[] args) {
		// Console inputs, 1 of 2.
		Scanner in = new Scanner(System.in);

		boolean boolVal;
		byte byteVal;
		char charVal;
		short shortVal;
		int intVal;
		long longVal;
		float floatVal;
		double doubleVal;
		
		// Console inputs, 2 of 2.
		System.out.println("Please type in a boolean value:");
		boolVal = in.nextBoolean();
		
		System.out.println("Please type in a byte value:");
		byteVal = in.nextByte();

		System.out.println("Please type in a char value:");
		charVal = in.next().charAt(0);
		
		System.out.println("Please type in a short value:");
		shortVal = in.nextShort();

		System.out.println("Please type in a integer value:");
		intVal = in.nextInt();
		
		System.out.println("Please type in a long value:");
		longVal = in.nextLong();

		System.out.println("Please type in a float value:");
		floatVal = in.nextFloat();
		
		System.out.println("Please type in a double value:");
		doubleVal = in.nextDouble();
		
		// Print out the values.
		System.out.println("Boolean value: " + boolVal);
		System.out.println("Byte value:    " + byteVal);
		System.out.println("Char value:    " + charVal);
		System.out.println("Short value:   " + shortVal);
		System.out.println("Integer value: " + intVal);
		System.out.println("Long value:    " + longVal);
		System.out.println("Float value:   " + floatVal);
		System.out.println("Double value:  " + doubleVal);
	}

}
