package lb;

public class LB11Print_All_Even_Words_In_A_String {

	public static void main(String[] args) {
		String s = "Siddharth        Sharath   Gaurav  Guruprasad";
		String s1[] = s.split("\s+");
		for (String s2 : s1) {
			int lengthOfString = s2.length();
			if ((lengthOfString & 1) == 0) {
				System.out.println(s2);
			}

		}

	}

}
