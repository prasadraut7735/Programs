package SimpleProgram;

public class ReverseString {

	public static void main(String[] args) {
		String original = "Enter Value";
		String rev = "";
		int len = original.length();
		for (int i = len - 1; i >= 0; i--) {
			rev = rev + original.charAt(i);
		}
		System.out.println(rev);
	}
}
