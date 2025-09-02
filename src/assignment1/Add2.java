package assignment1;

import java.util.Scanner;
public class Add2 {

	public static void main(String[] args) {
		
		//program to take input from user and add two number
		//to take input from user, you should have to create object of scanner class
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter first number: ");
		int a=sc.nextInt();      //get user input a
		
		System.out.print("Enter sencond number: ");
		int b=sc.nextInt();      // get user input b
		
		int add=a+b;
		
		System.out.println("addition of two number: "+add);

	}

}
