package Strings;

public class StringRev {

	public static void main(String[] args) {
		String name = "kalyan";
		String newname = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			newname = newname + name.charAt(i);		}
		System.out.println(newname);
		
		System.out.println(name.equals(newname) ? "this is palindrome":"not palindrome");
	}

}
