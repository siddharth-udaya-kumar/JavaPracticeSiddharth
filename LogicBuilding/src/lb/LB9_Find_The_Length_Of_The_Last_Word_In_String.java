package lb;

public class LB9_Find_The_Length_Of_The_Last_Word_In_String {

	public static void main(String[] args) {
		String s1 = "    Hello   World  ";
		s1 = s1.trim();
		System.out.println(s1);
		int count = 0;
		char indexArray[] = s1.toCharArray();
		for (int i = indexArray.length - 1; i >= 0; i--) {
			if (indexArray[i] != ' ') {
				count = count + 1;
			} else {
				if (count > 0) {
					System.out.println("Length of the last word of the string is " + count);
					break;
				}
			}
		}
	}

}
