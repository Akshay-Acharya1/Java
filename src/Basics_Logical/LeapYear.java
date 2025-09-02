package Basics_Logical;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a year"); //a e i o u
		int year = sc.nextInt();
		
		if (((year % 4 == 0) && (year % 100 != 0)) || (year % 400 == 0)) {
		System.out.println("Given year a leap year");
		// if(c==a || c == e)
		} else {
		System.out.println("Given year is not a leap year");
		}

	}

}
