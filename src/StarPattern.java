
public class StarPattern {
	
	public static void main(String args[])
	{
		for(int i=1;i<=4;i++)  
		{
			//i=1, 1<=4 true
			//i=2, 2<=4 true
			for(int j=1;j<=i;j++)
			{
				//j=1; 1<=1 true
				//j-2; 2<=1 false
				
				
				System.out.print("*");
			}
			System.out.println(" ");
		}
	}

}
/*    *   
 */