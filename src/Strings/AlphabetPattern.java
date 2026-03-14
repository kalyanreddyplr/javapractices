package Strings;

public class AlphabetPattern {

	public static void main(String[] args) {

		int n = 6;

		for (int i = 0; i <= n; i++) {
			for (char c = 'A'; c < c + i; c++) 

				System.out.print(c);
			

			System.out.println();

		}

	}

}
