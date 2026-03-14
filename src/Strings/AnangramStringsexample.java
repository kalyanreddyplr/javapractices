package Strings;

import java.util.Arrays;

public class AnangramStringsexample {

	public static void main(String[] args) {

		String s1 = "listen";

		String s2 = "silent";

		char ch[] = s1.toCharArray();

		char ch2[] = s2.toCharArray();

		Arrays.sort(ch);
		Arrays.sort(ch2);

		if (Arrays.equals(ch, ch2)) {

			System.out.println("thhhhh");
		}
	}
}
