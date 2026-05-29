package SimpleProgram;

public class CountOfGiveraNumber {
	public static void main(String[] args) {
		int number = 67543536;
		int count = 0;

		while (number > 0) {
			number = number / 10;
			count++;
		}
		System.out.println(count);
	}
}
