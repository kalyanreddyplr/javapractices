package feb;

public class StringReverse {

	public static void main(String[] args) {

		String name = "MOM";

		System.out.println(name.length());

		char[] ch = name.toCharArray();

		String newString = "";

		for (int i = name.length() - 1; i >= 0; i--) {

			newString = newString + name.charAt(i);

		}

		System.out.println("newString  =" + newString);

		System.out.println(newString.equals(name) ? "This is palindrome" : "Not a palindrome");
	}
}
