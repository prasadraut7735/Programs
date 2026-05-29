package SimpleProgram;

public class DescendingOrder {
	public static void main(String[] args) {
		int[] x = { 53, 64, 12, 45, 65 };
		int temp = 0;

		for (int i = 0; i < x.length; i++) {
			for (int j = 0; j < x.length; j++) {
				if (x[i] > x[j]) {
					temp = x[i];
					x[i] = x[j];
					x[j] = temp;
				}
			}
		}
		for (int i = 0; i < x.length; i++) {
			System.out.println(x[i]);
		}
	}
}
