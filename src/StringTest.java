
/**
 * A class for testing strings.
 */
public class StringTest {

	public static void main(String[] args) {
		
		String str1 = "hello";
		String str2 = "Joonas";
		String str3;
		
		// String operations, 1 of 3 and 2 of 3.
		
		// Welcome.
		str3 = "You are " + str2;
		System.out.println("Welcome: " + str3);
		
		// Length.
		System.out.println("Length: " + str1.length());
		
		// Substring.
		System.out.println("Sub: "+ str3.substring(0,5));
		
		// Upper case.
		System.out.println("Uppercase: " + str2.toUpperCase());
		
		// String operations, 3 of 3.
		System.out.println(str1.compareTo(str2));
		System.out.println(str1.equals(str2));
	}

}
