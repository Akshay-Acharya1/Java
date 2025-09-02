package assignment1;

import java.util.Scanner;

public class Program5 {

	public static void main(String[] args) {
		
		//create a scanner object to read input from the user
		Scanner sc=new Scanner(System.in);
				
		System.out.print("Enter first number: ");
		int a=sc.nextInt();      //read and store first input
				
		System.out.print("Enter sencond number: ");
		int b=sc.nextInt();      //read and store second input 
		
		System.out.print("Enter third number: ");
		int c=sc.nextInt();      //read and store third input
				
		System.out.print("Enter fourth number: ");
		int d=sc.nextInt();      //read and store fourth input 
		
		if(a==b && b==c && c==d) {
			System.out.println("all numbers are equal");
		} else {
				System.out.println("not all numbers are equal");
			}
		}

	}


