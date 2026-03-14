package Strings;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Stringjava {

	public static void main(String[] args) {

		String str = "this is Kalyan is this Harsha is JJ";

		Map<String, Integer> map = new HashMap();

		String[] arr = str.split(" ");

		for (String m : arr) {

			map.put(m, map.getOrDefault(m, 0) + 1);

		}

		System.out.println(map);

		Set<String> set = new HashSet();

		for (String m : arr) {
			set.add(m);
		}

		System.out.println(set);

		String temp = "";

		for (String m : arr) {

			char first = m.charAt(0);

			String remain = m.substring(1);

			if (Character.isUpperCase(first)) {

				first = Character.toLowerCase(first);
			}

			else

			{

				first = Character.toUpperCase(first);
			}
			temp = temp + first + remain + " ";

		}

		System.out.println(temp);
	}

}
