package kalyan;

import java.util.*;
import java.util.Set;

public class RemoveDuplicatesFromStrings {

	public static void main(String[] args) {

		String name = "Kalyan";

		Set<Character> k = new HashSet();

		String temp = "";

		for (char c : name.toCharArray()) {

			if (k.add(c)) {
				temp = temp + c;
			}

		}

		System.out.println(k);

		System.out.println(temp);

	}

}
