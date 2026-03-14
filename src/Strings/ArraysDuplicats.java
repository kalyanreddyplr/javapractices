package Strings;

import java.util.HashSet;

import java.util.*;

public class ArraysDuplicats {

	public static void main(String[] args) {

		int arr[] = { 2, 4, 2, 4, 5, 6, 8, 9, 12 };

		Set<Integer> seem = new HashSet<>();

		Set<Integer> dup = new HashSet<>();

		for (int a : arr) {

			if (!seem.add(a))

				dup.add(a);

		}

		System.out.println(seem);
		System.out.println(dup);

	}

}
