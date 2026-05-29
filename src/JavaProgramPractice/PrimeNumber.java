package JavaProgramPractice;

public class PrimeNumber {

	public static void main(String[] args) {
		int num = 11;
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				System.out.println("Not prime");
				return;
			}
		}
		System.out.println("Prime");

		System.out.println("======================");
		
		for (int i = 2; i < 100; i++) {
			boolean isPrime = true;
			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					isPrime = false;
					break;
				}

			}
			if (isPrime) {
				System.out.println("Is Prime number" + i);
			}
		}

	}
}
