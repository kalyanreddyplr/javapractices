package feb;

public class AscendingOrder {

	public static void main(String[] args) {

		int a[] = { 2, 1, 4, 6, 3, 5, 29,100,2 };

		for (int i = 0; i < a.length; i++)

		{

			for (int k = i + 1; k < a.length; k++) {

				if (a[i] > a[k]) { // 1>2

					int temp = a[i];

					a[i] = a[k];

					a[k] = temp;

				}
			}
		}

		for (int j = 0; j < a.length; j++) {

			System.out.println(a[j]);
		}
	}

}
