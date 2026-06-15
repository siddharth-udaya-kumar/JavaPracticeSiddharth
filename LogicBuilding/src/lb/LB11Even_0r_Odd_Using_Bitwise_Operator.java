package lb;

public class LB11Even_0r_Odd_Using_Bitwise_Operator {

	public static void main(String[] args) {
		int number = 32;
		if ((number & 1) == 1) {
			System.out.println("Odd");

		} else {
			System.out.println("Even");
		}
	}

}
