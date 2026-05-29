package SimpleProgram;

public class ReverseTheNumber {

	public static void main(String[] args) {
		int number = 7862;
		int reverse = 0;

		while (number > 0) {
			int lastDigit = number % 10;
			reverse = reverse * 10 + lastDigit;
			number = number / 10;
		}
		System.out.println(reverse);
	}
}
