package JavaProgramPractice;

public class LargestNumber {

	public static void main(String[] args) {
		int[] a = { 45, 76, 98, 54 };
		int temp = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < i; j++) {
				if (a[i] > a[j]) {
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
	}
}
