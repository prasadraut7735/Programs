package SimpleProgram;

public class PallindromNumber {
	public static void main(String[] args) {
		int number = 321;
		int originalNumber = number;
		int reverse = 0;

		while (number > 0) {
			int lastDigit = number % 10;
			reverse = reverse * 10 + lastDigit;
			number = number / 10;
		}
		if (originalNumber == reverse) {
			System.out.println(originalNumber + " :Number is pallindrome");
		} else {
			System.out.println(originalNumber + " :Number is not pallindrome");
		}
		
	}
}

