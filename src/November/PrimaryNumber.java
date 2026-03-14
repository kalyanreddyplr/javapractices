package November;

public class PrimaryNumber {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int n=90;
		int count=0;
		
		for(int i=1;i<=n;i++)
		{
			
			if(n%i==0)
			{
				
				count++;
			}
		}
		
		
		
		System.out.println(count ==2 ?"primare":"not a primary");
		if(count==2)
		{
			
			System.out.println("primary");
		}
		
		else
			System.out.println("not a primare");
	}

}
