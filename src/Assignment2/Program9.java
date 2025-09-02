package Assignment2;

public class Program9 {

	public static void main(String[] args) {
		
		for(int i=1;i<=5;i++) {  //outerloop for rows
			
			for(int j=1;j<=5;j++) {  //innerloop for columns
				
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

