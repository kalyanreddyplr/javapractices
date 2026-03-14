package kalyan;

public class RemoveDuplciateswithoutSet {

	public static void main(String[] args) {

		String name = "kalyan";

		int dd = name.indexOf('n');

		System.out.println(dd);

		String temp = "";

		for (char c : name.toCharArray()) {

			if (temp.indexOf(c) == -1) {
				temp = temp + c;

			}

		}
		System.out.println(temp);

	}

}
