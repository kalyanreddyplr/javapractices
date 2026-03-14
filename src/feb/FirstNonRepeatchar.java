package feb;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatchar {

	public static void main(String[] args) {

		String name = "leaasbbcddef";

		Map<Character, Integer> map = new LinkedHashMap<>();

		for (Character c : name.toCharArray()) {

			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		System.out.println(map);

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {

			if (entry.getValue() == 1) {

				System.out.println(entry.getKey());

				break;
			}
		}

	}     

}
