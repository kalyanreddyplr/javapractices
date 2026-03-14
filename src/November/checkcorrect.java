package November;

public class checkcorrect {

	public static void main(String[] args) {

		String n = "{{{{{}}}}}}}";
		char[] charArray = n.toCharArray();

		int openBraces = 0;
		int close = 0;

		for (int i = 0; i < charArray.length; i++) {

			if (charArray[i] == '{') {
				openBraces++;
			}

			if (charArray[i] == '}') {
				close++;
			}

		}
		System.out.println("openBraces " + openBraces);
		System.out.println("close  " + close);

		char[] arr = n.toCharArray();

		char open = '{';
		char closee = '}';

		int opencount = 0;
		int closecount = 0;
		for (char k : arr) {
			if (k == '{') {
				opencount++;
			} else if (k == closee) {
				closecount++;
			}
		}

		System.out.println("Open count  : " + opencount);
		System.out.println("Close count : " + closecount);

		System.out.println(opencount == closecount ? "VALID" : "NOT VALID");
	}
}
