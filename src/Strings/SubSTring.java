package Strings;

public class SubSTring {

	public static void main(String[] args) {

		String name = "Kalyan reddy Reddy virat main Java";

		String[] arr = name.split(" ");

		String result = "";

		for (String kk : arr) {

			char first = kk.charAt(0);

			String rem = kk.substring(1);

			if (Character.isLowerCase(first))

			{

				first = Character.toUpperCase(first);
			}

			else

			{

				first = Character.toLowerCase(first);
			}

			result = result + first + rem + " ";

		}

		System.out.println(result);

	}
}