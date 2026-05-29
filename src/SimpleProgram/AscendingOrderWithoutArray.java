package SimpleProgram;

public class AscendingOrderWithoutArray {

	public static void main(String[] args) {
		int a = 23;
		int b = 75;
		int c = 32;
		int temp;

		if (a > b) {
			temp = a;
			a = b;
			b = c;
			c = temp;
		}
		if (a > c) {
			temp = a;
			a = b;
			b = c;
			c = temp;
		}
		if (b > c) {
			temp = b;
			b = c;
			c = temp;
		}
		System.out.println(a + " " + b + " " + c + " ");
	}
}
