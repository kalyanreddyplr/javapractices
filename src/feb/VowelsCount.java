package feb;

public class VowelsCount {

	public static void main(String[] args) {

		String name = "Kalyan";

		String newname = name.toLowerCase();

		System.out.println(name);
		System.out.println(newname);

		int vowels = 0;

		int nonvowels = 0;

		for (int i = 0; i < name.length(); i++) {
			char a = name.charAt(i);

			if (a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u') {

				vowels++;
			}

			else
				nonvowels++;

		}

		System.out.println("vowels = " + vowels);

		System.out.println("vowels  " + nonvowels);

	}

}
