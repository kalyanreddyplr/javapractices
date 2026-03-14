package feb;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Stringanonagram {

	public static void main(String[] args) {

		String a = "ajay";

		String b = "jaya";

		String name = "KALYANREDDY";

		String[] chars = name.split("");

		char c[] = name.toCharArray();

		Set<Character> set = new HashSet();

		for (Character ch : c) {

			if (!set.add(ch))

			{
				System.out.println("Duplicates" + ch);

			}

			System.out.println("dddd " + ch);
		}
		char[] cC = a.toCharArray();

		char[] d = b.toCharArray();

		Arrays.sort(c);
		Arrays.sort(d);

		if (c.length == d.length) {

			if (Arrays.equals(c, d)) {
				System.out.println("aaaaa");
			} else

			{

				System.out.println("hjgfhffjf");
			}

		}
	}

}
