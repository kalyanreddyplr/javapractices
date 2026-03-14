package November;

public class StringRev {

	public static void main(String[] args) {
		String name = "KALYAN";
		String newname = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			newname = newname + name.charAt(i);
		}
		System.out.println(newname);
	}
}
