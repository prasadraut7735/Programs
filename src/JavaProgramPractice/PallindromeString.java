package JavaProgramPractice;

public class PallindromeString {

	public static void main(String[] args) {
		String original = "ABC";
		String rev = "";

		for (int i = original.length() - 1; i >= 0; i--) {
			rev = rev + original.charAt(i);
		}
		System.out.println(rev);

		if (original.equals(rev)) {
			System.out.println("Is a Pallidrome String");
		} else {
			System.out.println("Is not a Pallidrome String");
		}
	}
}
