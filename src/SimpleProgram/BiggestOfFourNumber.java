package SimpleProgram;

public class BiggestOfFourNumber {

	public static void main(String[] args) {
		int a = 374;
		int b = 964;
		int c = 975;
		int d = 643;

		if (a > b && a > c && a > d) {
			System.out.println("a is biggest number");
		}
		if (b > c && b > d && b > a) {
			System.out.println("b is a biggest number");
		}
		if (c > a && c > b && c > d) {
			System.out.println("c is biggest number");
		}
		if (d > a && d > b && d > c) {
			System.out.println("d is biggest number");
		}
	}
}
