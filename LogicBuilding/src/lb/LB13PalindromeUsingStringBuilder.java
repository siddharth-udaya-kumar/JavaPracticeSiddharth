package lb;

public class LB13PalindromeUsingStringBuilder {

	public static void main(String[] args) {
		int number = 121;
		// Convert this number to String
		String originalNumberInString = Integer.toString(number);
		// another way
		String originalNumberInString2 = number + "";// will be consider as string
		// Reverse this String and for that I will be using a special class
		// String Builder
		StringBuilder reverseStringBuilder = new StringBuilder(originalNumberInString);
		String reverseString = reverseStringBuilder.reverse().toString();
		if (originalNumberInString.equals(reverseString)) {
			System.out.println("Palindrome Number");
		} else
			System.out.println("Not Palindrome Number");
	}

}
