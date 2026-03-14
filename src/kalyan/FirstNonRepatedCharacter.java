package kalyan;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepatedCharacter {

	public static void main(String[] args) {

		String name = "kalyan";

		Map<Character, Integer> map = new LinkedHashMap<>();

		for (char c : name.toCharArray()) {

			map.put(c, map.getOrDefault(c, 0) + 1);

		}

		System.out.println(map);

		for (Map.Entry<Character, Integer> mm : map.entrySet()) {

			if (mm.getValue() == 2) {

				System.out.print(mm.getKey());
				break;
			}
		}

	}

}
