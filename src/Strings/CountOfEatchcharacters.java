package Strings;

import java.util.HashMap;
import java.util.Map;

public class CountOfEatchcharacters {

	public static void main(String[] args) {

		String name = "KALYANREDDYYY";

		char ch[] = name.toCharArray();

		Map<Character, Integer> map = new HashMap<Character, Integer>();

		for (Character c : ch) {

			map.put(c, map.getOrDefault(c, 0) + 1);

		}

		System.out.println(map);
	}

}
