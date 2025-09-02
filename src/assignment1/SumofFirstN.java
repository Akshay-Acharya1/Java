package assignment1;

public class SumofFirstN {

	public static void main(String[] args) {
		
		//Print sum of first 15 numbers using for and while loop		
		//using for loop
		int sumf=0;
		for(int i=1;i<=15;i++) {
			sumf +=i;	
			System.out.println("Sum of first 15 numbers using for loop:"+sumf);
		}
		//using while loop
		int sumw=0;
		int k=1;
		while(k<=15) {
			sumw +=k;
			k++;
			System.out.println("Sum of first 15 numbers using while loop:"+sumw);
		}

	}

}



