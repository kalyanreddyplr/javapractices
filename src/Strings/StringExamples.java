package Strings;

public class StringExamples {

	public static void main(String[] args) {

		String a = "kalyan";

		String dd = new String("kalyan");

		String ab = "kalyan";

		System.out.println(a.equals(dd));

		System.out.println(a == dd);

		System.out.println(a.length());

		System.out.println(a.concat(ab).concat("  ".concat(ab)));

		char arr[] = { 'a', 'b', 'e', 'k', 'u' };

		String kk = new String(arr, 2, 1);

		System.out.println(kk);

		int kalyan = 900;

		System.out.println();
		String name = "kalyan";
		name.concat("kalyan");

		System.out.println(name);

	}

}
