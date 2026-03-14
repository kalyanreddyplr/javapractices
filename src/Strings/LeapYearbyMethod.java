package Strings;

public class LeapYearbyMethod {

	public static boolean LeapYear(int year) {

		return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

	}

	public static void main(String[] args) {

		int year = 1989;

		if (LeapYear(year)) {
			System.out.println("This is leap year " + year);

		}

		else

			System.out.println("This is not leap year " + year);

	}

}
