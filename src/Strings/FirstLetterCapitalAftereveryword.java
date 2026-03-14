package Strings;

public class FirstLetterCapitalAftereveryword {

	public static void main(String[] args) {

		String name = "Kalyan reddy Reddy virat main Java";

		String result = "";

		String arr[] = name.split(" ");

		for (String s : arr) {

			char c = s.charAt(0);

			String rem = s.substring(1);

			result = result + Character.toUpperCase(c) + rem + " ";

		}

		System.out.println(result);

	}
}
