package Assignment2;

import java.util.Scanner;

public class Program5 {
	// Program to swap two number   
	
	public static void main(String[] args) {    	
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();  //12

        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();  //13


        System.out.println("Before swapping:");
        System.out.println("No1: " + num1);
        System.out.println("No2: " + num2);


        // Without using third variable    - we use arithmetic operators method
        num1 = num1 + num2;    // 12=12+13= 25
        num2 = num1 - num2;    // 13=25-13= 12
        num1 = num1 - num2;    // 25= 25-12=13

        System.out.println("After swapping:");
        System.out.println("No1: " + num1);
        System.out.println("No2: " + num2);
    }
}
