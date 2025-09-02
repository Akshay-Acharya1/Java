package assignment1;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		
		//1996, 2000, 2004,...is the leap year
		// create object of scanner class to get user input
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter the year: ");
		int y=s.nextInt(); //value of year		
		
		if(y%400==0)
		{
			System.out.println("\n"+y+ " is the leap year");
		} 
		else if(y%100==0)
		{
			System.out.println("\n"+y+ " is not the leap year");
		}
		else if(y%4==0)
		{
			System.out.println("\n"+y+ " is the leap year");
		}
		else
		{
			System.out.println("\n"+y+ " is not the leap year");
		}

	}

}
