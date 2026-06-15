package lb;

public class LB11_Print_The_Length_Of_The_Last_Word_In_String {

	public static void main(String[] args) {
		String s = " Hello     World ";
		int count = 0;
		for (int i = s.length() - 1; i >= 0; i--) {
			if (s.charAt(i) != ' ') {
				count++;
			} else {
				if (count > 0) {
					System.out.println("The Length of the last word in the string " + count);
					break;
				}
			}
		}
	}

}
