package Strings;

public class FirstNonRepeatCharacterinstring {

	public static void main(String[] args) {

		String name = "KALYAN";

		for (int i = 0; i <name.length(); i++) {

			boolean unique = true;

			for (int j = 0; j < name.length(); j++) {

				if (i != j && name.charAt(i) == name.charAt(j)) {

					unique = false;
					break;
				}
			}

			if (unique) {

				System.out.println(name.charAt(i));
				
				break;
			}
		}

	}

}
