package javapractice.javaeight;

import java.util.Arrays;

public class TestMy {

	public static void main(String[] args) {

		int a = 5;
		System.out.println("Before" + a);// 6
		System.out.println(changeIntvalue(a));
		// System.out.println("After" + a);//6

		int[] val = new int[] { 2, 4, 7 }; ///abc 789666
		System.out.println("Before" + Arrays.toString(val)); /// 247

		changeIntvalue2(val);
		System.out.println("After" + Arrays.toString(val)); // 2 4 7 wrong

	}
										//5
	private static int changeIntvalue(int a) {
		
		// a --> 5
	return	a++; // -->6;
	}
										// abc 78966
	private static void changeIntvalue2(int[] val) {
		
		// val 2,47 
		
		int[] ggg=Arrays.copyOf(val, val.length);
		
		
		
		ggg[0]++;
		ggg[1]++;
		ggg[2]++;
	}

	
	// primitive data types  /// refrence data type
	 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
