package SimpleProgram;

public class FindVowelsConsonent {

	public static void main(String[] args) {
		String value = "WelCome";

		for (int i = 0; i < value.length(); i++) {
			char ch = value.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				System.out.println(ch + ": Is a vowel");
			} else {
				System.out.println(ch + ": Is a consonent");
			}
		}

	}
}
