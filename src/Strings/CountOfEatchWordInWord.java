package Strings;

import java.util.HashMap;
import java.util.Map;

public class CountOfEatchWordInWord {

	public static void main(String[] args) {

		String word = "kalyan is develper tt tt";

		String[] s1 = word.split(" ");

		Map<String, Integer> map = new HashMap<>();

		for (String s : s1) {

			map.put(s, map.getOrDefault(s, 0) + 1);
		}

		System.out.println(map);

	}

}
