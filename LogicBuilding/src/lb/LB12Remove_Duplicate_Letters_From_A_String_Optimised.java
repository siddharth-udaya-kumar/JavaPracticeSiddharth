package lb;

import java.util.LinkedHashSet;
import java.util.Set;

public class LB12Remove_Duplicate_Letters_From_A_String_Optimised {
	public static void main(String[] args) {
		String s = "Java";
		char sArray[] = s.toCharArray();
//		String result = "";
		StringBuilder sb = new StringBuilder();
		Set<Character> x = new LinkedHashSet<Character>();
		for (char y : sArray) {
			if (x.add(y)) {
//				result = result + y;
				sb.append(y);

			}
		}
		System.out.println(sb);
	}
}
