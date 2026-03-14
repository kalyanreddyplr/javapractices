package Strings;

import java.util.HashMap;
import java.util.Map;

public class Anagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1 = "listen";
		String s2 = "silent";

		Map<Character, Integer> map = new HashMap<>();

		for (char c : s1.toCharArray()) {

			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		for (char c2 : s2.toCharArray()) {

			map.put(c2, map.getOrDefault(c2, 0) - 1);
		}

		boolean isAnagram = true;

		for (int value : map.values()) {

			if (value != 0) {
				isAnagram = false;
				break;

			}
		}

		System.out.println(isAnagram ? "anagram" : "nooo");
	}

}
