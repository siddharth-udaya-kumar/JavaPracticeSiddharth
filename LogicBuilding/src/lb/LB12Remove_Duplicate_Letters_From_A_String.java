package lb;

import java.util.LinkedHashSet;
import java.util.Set;

public class LB12Remove_Duplicate_Letters_From_A_String {
	public static void main(String[] args) {
		String inputs = "Java";
		String result = "";
		char inputChar[] = inputs.toCharArray();
		Set<Character> inputLinkedHashSet = new LinkedHashSet<Character>();
		for (char input : inputChar) {
			boolean uniqueInput = inputLinkedHashSet.add(input);
			if (uniqueInput) {
				result = result + input;
			}

		}
		System.out.println(result);

	}
}
