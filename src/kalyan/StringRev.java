package kalyan;

public class StringRev {
	public static void main(String[] args) {

		String name = "kalyan";
		StringBuilder b = new StringBuilder(name);

		System.out.println(b);

		b.reverse().toString();

		System.out.println(b);

		System.out.println(name);
	}
}
