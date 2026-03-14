package feb;

public class Primenumber {

	public static String prime(int a) {

		int count = 0;
		for (int i = 1; i <= a; i++) {

			if (a % i == 0) {
				count++;

			}

		}

		if (count == 2) {

			return " This is prime";
		}

		else
			return "Not a prime";
	}

	public static void main(String[] args) {

		String result = Primenumber.prime(70);

		System.out.println(result);

	}

}
