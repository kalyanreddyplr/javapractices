package kalyan;

public class LeapYear {
	public static void main(String[] args) {

		int y = 9000;

		if (y % 400 == 0 || (y % 4 == 0 && y % 100 != 0)) {
			System.out.println("leap");

		}

		else

			System.out.println("Not a leap year");

	}
}