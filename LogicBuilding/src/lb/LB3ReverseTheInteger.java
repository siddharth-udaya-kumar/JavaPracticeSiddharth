package lb;

public class LB3ReverseTheInteger {

	public static void main(String[] args) {
		int number = 123;
		int reverse = 0;
		int lastDigit;
		while (number != 0) {
			lastDigit = number % 10;
			reverse = reverse * 10 + lastDigit;
			number = number / 10;
		}
		System.out.println(reverse);
	}

}
