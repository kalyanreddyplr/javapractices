package Strings;

public class CreateingString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		char[] k = { 'k', 'v', 'r', 't' };

		char[] ch = { 't', 'p', 'o', 'i', 'n', 't' };

		String s = new String(ch);

		String fff = new String(k);

		String name = "kalyan";

		String newname = "kalyan";

		System.out.println(name == newname);

		String virat = new String("Virat");

		String newVirat = new String("Virat");

		System.out.println(virat == newVirat);
		System.out.println(virat.equals(newVirat));

	}
}
