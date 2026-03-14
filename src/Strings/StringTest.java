package Strings;

import java.util.*;

public class StringTest {

	public static void main(String[] args) {

		String name = "Kalyan reddy Reddy virat main Java";

		Map<String, Integer> map = new HashMap();

		String arr[] = name.split(" ");

		for (String k : arr) {

			map.put(k, map.getOrDefault(k, 0) + 1);

		}

		for (Map.Entry<String, Integer> ll : map.entrySet()) {
			if (ll.getValue() > 1) {

				System.out.println(ll.getKey());

			}
		}

		System.out.println(map);

	}
}
