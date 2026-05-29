package JavaProgramPractice;

public class RepeatativeCharInString {

	public static void main(String[] args) {
		String str = "accenture";
		int len = str.length();
		int count = 0;
		/*
		 * String str1 = str.toLowerCase(); for (int i = len - 1; i >= 0; i--) { if
		 * (str.charAt(i) == 'e') { count++; } } System.out.println(count);
		 */

		char ch[] = str.toCharArray();
		for (char e : ch) {
			if (e == 'e' || e == 'E') {
				count++;
			}
		}
		System.out.println(count);
	}
}
