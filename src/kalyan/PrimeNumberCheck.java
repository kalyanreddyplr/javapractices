package kalyan;

public class PrimeNumberCheck {
	public static void main(String[] args) {

		int a = 567;

		int count = 0;

		for (int i = 1; i <= a; i++) {

			if (i % 2 == 0) {

				count++;

			}
		}

		System.out.println(count == 2 ? "PrimeNumber" : "Not a PrimeNumber");
	}
}
