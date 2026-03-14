package feb;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListExample {

	public static void main(String[] args) {

		List<Integer> ii = new ArrayList<>();

		ii.add(2);

		ii.add(24);

		ii.add(4);
		ii.add(8);

		for (Integer i : ii) {

			System.out.println(i);
			
			
			
			
		List<WebElement> options=driver.findElement(By.xpath("kallallall"));
		
		
		
		List<String> listelements=new ArrayList<>();
		
		
	for(WebElement ee:options)
	{
		
		listelements.add(getText());
		
		
		
	}
	
	Set<String> set=new HashSet<String>(listelements);
	
	
	
	if(listelements.size()==set.size())
	{
		
		System.out.println("Thir is no duplicates");
	}
	
	else
		
		System.out.println("Having duplicates");
		}
	}
}
