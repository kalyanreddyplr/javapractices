package feb;

public class CountOfGivenNumber {

	public static void main(String[] args) {

		int a = 12334;

		int count = 0;

		int rem = 0;

		while (a > 0) {
			rem = a % 10;

			count = count + rem;

			a = a / 10;
		}

		System.out.println(count);

	}

}
