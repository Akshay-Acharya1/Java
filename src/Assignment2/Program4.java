package Assignment2;

import java.util.Scanner;

public class Program4 {
	// Program to swap two number   
	
	public static void main(String[] args) {    	
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt(); 


        System.out.println("Before swapping:");
        System.out.println("No.1: " + num1);
        System.out.println("No.2: " + num2);

        // Using third variable
        int temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("After swapping:");
        System.out.println("No.1: " + num1);
        System.out.println("No.2: " + num2);
    }
}
