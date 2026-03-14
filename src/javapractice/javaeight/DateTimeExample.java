package javapractice.javaeight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateTimeExample {

	public static void main(String[] args) {

		LocalDate date = LocalDate.now();

		LocalTime time = LocalTime.now();

		System.out.println(date);

		System.out.println(time);

		LocalDateTime dataandtime = LocalDateTime.now();

		System.out.println(dataandtime);

	}

}
