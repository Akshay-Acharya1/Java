package Assignment2;

import java.util.Scanner;

public class Program6 {

	public static void main(String[] args) {
		
		int num;
		long fact=1;
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter number:");
		num=sc.nextInt();    //suppose num =5
		
		for (int i=1; i<=num; ++i) {  
			// 1st iteration
			// i=1 1<=5 true
			
			// 2nd iteration                 
			// loop counter i increments to 2
			// i=2 2<=5 - true
			fact *=i;          // fact=fact*i;
			// fact value is 1
			// fact= 1*1=1
			// now fact value is 1
			
			/// current fact value is previous one
			// fact= 1*2=2
			// now fact value is 2
			
			//process continous  fourth iteration, factorial becomes 24 (6 * 4)
			// In the fifth iteration, factorial becomes 120 (24 * 5)
		}
		System.out.println("Factorial of number is:" +fact);

	}

}

/*  Uses a for loop to iterate from 1 to num 
    In each iteration, multiplies the current factorial value by the loop counter i 
    and stores the result back in factorial.                                           */
