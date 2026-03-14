package kalyan;

import java.util.Arrays;

public class AnagramString {

	public static void main(String[] args) {

		String s1 = "kalyan";
		String s2 = "kalynas";

		
		
		if(s1.length() !=s2.length())
		{
			
			System.out.println("Not a anagram");
			
			return;
		}
		char c[] = s1.toCharArray();

		char c2[] = s2.toCharArray();

		Arrays.sort(c);

		Arrays.sort(c2);

		if (Arrays.equals(c, c2)) {

			System.out.println("anagram String");
		}
		
		else
			
			System.out.println("not");

	}

}
