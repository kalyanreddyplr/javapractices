package Strings;

import java.util.Arrays;

public class anangramStrings {

	public static void main(String[] args) {

		String a = "kalyan";

		String b = "kalynadd";

		System.out.println(a.length() != b.length() ? "not a anagram" : "mabyy");

		char ch[] = a.toCharArray();
		char cb[] = b.toCharArray();

		Arrays.sort(cb);
		Arrays.sort(ch);

		if (Arrays.equals(ch, cb)) {

			System.out.println("gggg");
		}

	}
}
