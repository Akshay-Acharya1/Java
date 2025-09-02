package Assignment2;

import java.util.Scanner;

public class Program3 {
	// In this program we have to check number is cosecutive or not
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter the third number: ");
        int num3 = sc.nextInt();

        if (Math.abs(num1 - num2) == 1 && Math.abs(num2 - num3) == 1) {
            System.out.println("The numbers are consecutive.");
        } else {
            System.out.println("The numbers are not consecutive.");
        }
    }
}

/* Consecutive numbers are numbers that follow each other in sequence, with a 
   difference of 1 between each number.    
   For example:
   2, 3, 4 are consecutive numbers.
   10, 11, 12 are consecutive numbers.
   -4, -3, -2 are also consecutive numbers.

                                                  */