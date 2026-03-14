package kalyan;

public class ReverseNumber {

	public static void main(String[] args) {

		int n = 12321;

		//int rem = 0;

		int rev = 0;

		int temp=n;
		while (n > 0) {
		//	rem = n % 10;
			rev = (rev * 10) + n%10;

			n = n / 10;
		}

		System.out.println(rev==temp?" This is palindrome ":"Not a palindrome");
	}

}
