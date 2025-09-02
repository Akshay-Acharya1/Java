package LogicalPrograms;

public class StarPattern2 {

	public static void main(String[] args) {
		
		for(int i=1;i<=5;i++) {  //Outerloop for rows
			
			// i<=5 - true    1
			
			for(int j=1;j<=5;j++) {  //innerloop for columns
				
				//1<=5 - true
				//2<=5 - true
				//3<=5 - true
				//4<=5 - true
				//5<=5 - true
				//6<=5 - false
				
				if(j<=i) {  //1<=1 - true  2<=1 - false  3<=1 - false  4<=1 - false  5<=1 - false
					System.out.print("* ");
				}
				else {
					System.out.print(" ");
					}
				}
				System.out.println();
			}
		}
	}
