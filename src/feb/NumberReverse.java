package feb;

public class NumberReverse {

	public static void main(String[] args) {

		int a = 12321;

		int rem = 0;

		int rev = 0;

		int temp = a;

		while (a > 0) {

			rem = a % 10;

			rev = (rev * 10) + rem;

			a = a / 10;

		}

		System.out.println(temp == rev ? " This is palindrome" : "Not a palindrome");
		System.out.println(rev);

	}

}
