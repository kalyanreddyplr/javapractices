package javapractice.javaeight;

public class Lambdaexpression {

	public static void main(String args[]) {

		Runnable r1 = new Runnable() {

			@Override
			public void run() {

				System.out.println("This is runnable class");

			}

		};

		Runnable r2 = () -> System.out.println("Hello from lambda runnable");

		r1.run();

		r2.run();

	}

}
