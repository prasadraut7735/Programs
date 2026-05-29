package SimpleProgram;

public class CountOfSmallCapCharAndNumber {
	public static void main(String[] args) {
		String value = "WelCome To Java Classes Tomarrow At 2:00 p.m!!";
		int count = 0;
		int count1 = 0;
		int count2 = 0;

		for (int i = 0; i < value.length(); i++) {
			if (value.charAt(i) >= 'a' && value.charAt(i) <= 'z') {
				System.out.println(value.charAt(i) + " is a small char");
				count++;
			}
			if (value.charAt(i) >= 'A' && value.charAt(i) <= 'Z') {
				count1++;
			}
			if (value.charAt(i) >= '0' && value.charAt(i) <= '9') {
				count2++;
			}
		}
		System.out.println(count + " : are the number of small character");
		System.out.println(count1 + " : are the number of capital character");
		System.out.println(count2 + " : are the numbers");
	}
}
