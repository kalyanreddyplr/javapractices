package Strings;

public class ReverseEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Kalyan reddy Reddy virat main Java";

		String[] arr = name.split(" ");

		String temp = "";
		for (String s : arr) {

			String rev = "";

			for (int i = s.length() - 1; i >= 0; i--) {

				rev = rev + s.charAt(i);

			}

			temp = temp + rev+" ";

		}

		System.out.println(temp);
	}

}
