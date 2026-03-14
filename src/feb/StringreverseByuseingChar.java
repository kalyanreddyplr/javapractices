package feb;

public class StringreverseByuseingChar {

	public static void main(String[] args) {

		String name = "KALYAN";

		System.out.println(name.charAt(1));
		String rev = "";

		char ch[] = name.toCharArray();

		for (int i = ch.length - 1; i >= 0; i--) {

			rev = rev + ch[i];

		}

		System.out.println(rev);

	}

}
