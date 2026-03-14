package march;


import java.util.*;
public class ArrayDecendingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int array[] = { 2, 4, 1, 6, 3, 7 };

		for (int i = 0; i < array.length; i++) {

			for (int j = i + 1; j < array.length; j++) {

				if (array[i] > array[j]) {

					int temp = array[i];

					array[j] = array[j];

					array[j] = temp;

				}
			}
		}
		for (int k = 0; k < array.length; k++) {

			System.out.println(array[k]);
		}
	}

}
