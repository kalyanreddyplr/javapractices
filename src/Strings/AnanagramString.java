package Strings;

import java.util.HashMap;
import java.util.Map;

public class AnanagramString {
	public static void main(String[] args) {

		String l1 = "listen";

		String l2 = "silent";

		Map<Character, Integer> map = new HashMap();

		for (char c : l1.toCharArray()) {

			map.put(c, map.getOrDefault(c, 0) + 1);

		}
		
		
		for(char d:l2.toCharArray())
		{
			
			map.put(d, map.getOrDefault(d, 0)-1);
			
			
		}
		
		boolean isanagram=true;
		
		for(int value :map.values())
		{
			
			if( value !=0)
			{
				
				isanagram =false;
				
				break;
			}
		}
		
		System.out.println(isanagram ? "anagram" : "nooo");
	}
}
