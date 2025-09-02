package assignment1;

import java.util.Scanner;

public class Mult {

	public static void main(String[] args) {
		
		//create a scanner object to read input from the user
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter first number: ");
		int a=sc.nextInt();      //read and store first input
		
		System.out.print("Enter sencond number: ");
		int b=sc.nextInt();      //read and store second input 
		
		int m=a*b;
		
		System.out.println("Multiplication of two number: "+m);


	}

}
