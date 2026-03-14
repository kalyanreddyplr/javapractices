
package javapractice.javaeight;

import java.util.Optional;

public class OptionalClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> kk = Optional.of("Kalyan");

		kk.ifPresent(n -> System.out.println(n.toUpperCase()));

		System.out.println(kk.orElse("default"));

	}

}
