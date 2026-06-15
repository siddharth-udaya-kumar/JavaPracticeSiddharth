package lb;

public class LB14PangramOrNot {

	public static void main(String[] args) {
		String input = "The quick brown fox jumps over the lazy dog";
		input = input.toLowerCase();
		boolean result = isPangram(input);
		if (result) {
			System.out.println("Pangram");
		} else {
			System.out.println("Not a pangram");
		}

	}

	private static boolean isPangram(String input) {
		if (input.length() < 26) {
			return false;
		}
		for (char i = 'a'; i <= 'z'; i++) {
			if (input.indexOf(i) < 0) {
				return false;
			}
		}
		return true;
	}
}
