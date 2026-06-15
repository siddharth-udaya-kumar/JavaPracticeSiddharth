package lb;

public class LB10Print_All_Even_Words_In_A_String {

	public static void main(String[] args) {
		String names = " Siddharth Gautham Guru Aakash";
		names = names.trim();
		String[] nameArray = names.split(" ");
		for (String s : nameArray) {
			if (s.length() % 2 == 0) {
				System.out.println(s);
			}
		}
	}

}
