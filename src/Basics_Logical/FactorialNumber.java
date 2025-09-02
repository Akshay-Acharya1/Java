package Basics_Logical;

import java.util.Scanner;

public class FactorialNumber {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int number= sc.nextInt();
		
		// 5 = 5*4*3*2*1 = 120
		
		int fac=1;
		
		for(int i=1; i<=number;i++)   //number=5  1 2 3 4 5
		{
			fac=fac*i;   //1=1*1=1 1=1*2=2 2=2*3=6 6=6*4=24 24=24*5=120  NowLoop stop becz it can iterate to given input number. ex. if given number is 5 then it iterate upto 5
		}
		System.out.print("Factorial of "+number+" is "+fac);

	}

}
