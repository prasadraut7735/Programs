package JavaProgramPractice;

public class DuplicateInArray {

	public static void main(String[] args) {
		int arr[] = { 12, 44, 93, 44, 25, 93, 31 };

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					System.out.println("Duplicates "+arr[i]);
				}
			}
		}

	}
}
