package November;

import java.util.HashMap;
import java.util.Map;

public class CountofEachWord {

	public static void main(String[] args) {

		String name = "KALYANREDDY";

		char ch[] = name.toCharArray();

		Map<Character, Integer> map = new HashMap<>();

		for (char c : ch) {

			map.put(c, map.getOrDefault(c, 0) + 1);

		}

		System.out.println(map);

	}
}
