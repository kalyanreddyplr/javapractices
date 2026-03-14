package November;

public class Fibonacciseries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 0;
		int b = 1;

		// 0,1,1,2,3,5
		System.out.print(a + "  " + b);

		for (int i = 1; i <= 10; i++) {

			
			int c=a+b;
			
			System.out.print(" " +c);
			
			a=b;
			b=c;
			
		}

	}

}
