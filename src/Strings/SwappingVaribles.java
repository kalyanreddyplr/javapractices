package Strings;

public class SwappingVaribles {

	public static void main(String args[]) {

		int a = 9;

		int b = 5;

		System.out.println("This Befor Swapping a=" + a + " B=" + b);

		int c = a;

		a = b;
		b = c;

		System.out.println("This after swapping a=" + a + " B=" + b);
	}

}