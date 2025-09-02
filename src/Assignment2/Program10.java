package Assignment2;

public class Program10 {

	public static void main(String[] args) {
		
		for(int i=5;i>=1;i--) {  //outerloop for rows
			//1<=5 - true    1
			
			for(int j=1;j<=i;j++) {  //innerloop for columns
				//5>=1 - true 1
				//4>=1 - true
				
				if(j<=i) {  
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}

}