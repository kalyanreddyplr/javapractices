package Strings;

public class Stringreveatchword {

	public static void main(String[] args) {
		String name = "Hi this is kalyan reddy";

		String[] words = name.split(" ");

		for (String word : words) {

			//System.out.println(word);
			
			
			String revword="";
			
			for(int i=word.length()-1;i>=0;i--)
			{
				
				revword=revword+word.charAt(i);
			}
			
			
			System.out.print(revword+" ");
		}

	}

}
