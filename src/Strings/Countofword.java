package Strings;

public class Countofword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "KALYAN";

		char ch[] = name.toCharArray();

		int count = 0;

		for (int i = 0; i < name.length(); i++) {

			count++;
		}

		System.out.println(count);

	}

}
