package Strings;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromString {

	public static void main(String[] args) {
		String name = "kalyanreddy";

		char arr[] = name.toCharArray();
		Set<Character> set = new HashSet<>();

		for (Character c : arr) {

			set.add(c);
		}

		System.out.println(set);

	}

}
