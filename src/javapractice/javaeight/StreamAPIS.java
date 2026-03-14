package javapractice.javaeight;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIS {

	public static void main(String[] args) {

		List<String> kk = Arrays.asList("kalyan", "kanna", "pandu", "kamalish");

	//	kk.stream().filter(name -> name.startsWith("k")).forEach(System.out::println);

		List<String> newnames = kk.stream().filter(newname -> newname.startsWith("k")).toList();

		newnames.forEach((System.out::println));

		//System.out.println(newnames + " new names-----:");

	}

}
