package kalyan;

public class CountVowlesandConsonants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "kalyanreddyaa";

		char ch[] = name.toCharArray();
		name.toLowerCase();

		int c = 0;
		int o = 0;

		for (char d : ch) {

			if (d >= 'a' && d <= 'z') {
				if ("aeiou".indexOf(d) >= 0)
					o++;
				else
					c++;

			}

		}

		System.out.println(c + "  " + o);

	}

}
