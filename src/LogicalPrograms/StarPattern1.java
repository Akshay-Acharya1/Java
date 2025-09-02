package LogicalPrograms;

public class StarPattern1 {

	public static void main(String[] args) {
		
		for(int i=1;i<=5; i++)	{
			
			// 1<=5 = true    1<=5 2<=5 3<=5..6<=5 = false      
			// 2<=5 = true  
			// 3<=5 = true
			// 4<=5 = true
			// 5<=5 = true
			// 6<=5 = false
			for(int j=1;j<=i;j++) {
				//1<=1 true 
				//2<=1 false 
				
				//1<=2 true
				//2<=2 true
				//3<=2 false
				
				//1<=3 true
				//2<=3 true
				//3<=3 true
				//4<=3 false
				
				//1<=4 true
				//2<=4 true
				//3<=4 true 
				//4<=4 true
				//5<=4 false
				
				//1<=5 true
				//2<=5 true
				//3<=5 true
				//4<=5 true
				//5<=5 true
				//6<=5 false
				System.out.print("*");
			}
			System.out.println();
		}	
	
	}
}

/*          *
 *          * *
 *          * * *
 *          * * * *
 *          * * * * *
 *          
 */




