package kalyan;

import java.util.HashMap;
import java.util.Map;

public class AnangramUseingHashmap {

	public static void main(String[] args) {

		String s1 = "listenS";

		String s2 = "silent";

		Map<Character, Integer> map = new HashMap();

		for (Character c : s1.toCharArray()) {

			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		for (Character c2 : s2.toCharArray()) {

			map.put(c2, map.getOrDefault(c2, 0) - 1);

		}

		boolean b = true;

		for (int value : map.values()) {

			System.out.println(value);
			if (value != 0) {

				b = false;

				break;
			}
		}

		System.out.println(b ? "anangram" : "not anagram");

	}

}
