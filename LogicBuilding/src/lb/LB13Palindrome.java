package lb;

public class LB13Palindrome {

	public static void main(String[] args) {
		int number = 311;
		int originalNumber = number;
		int reverse = 0;
		int palindromeNumber;
		int lastDigit;
		while (number != 0) {
			lastDigit = number % 10;
			reverse = reverse * 10 + lastDigit;
			number = number / 10;
		}
		if (originalNumber == reverse) {
			System.out.println("Palindrome");
		} else
			System.out.println("Not Palindrome");
		palindromeNumber = originalNumber - reverse;
		if (palindromeNumber == 0) {
			System.out.println("Palindrome Number");
		} else {
			System.out.println("Not a palindrome number");
		}
	}

}
