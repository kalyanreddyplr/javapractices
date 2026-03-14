package kalyan;

public class FindMaxAndMin {

	public static void main(String[] args) {

		int arr[] = { 1, 4, 2, 6, 7, 8, -1, 44 };

		int min = arr[0];

		int max = arr[0];

		for (int i = 0; i < arr.length; i++) {

			System.out.println(arr[i]);

			if (arr[i] < min)

			{

				min = arr[i];
			}

			if (arr[i] > max) {

				max = arr[i];
			}
		}

		System.out.println(min + " " + max);
	}
}
