package Assignment2;

import java.util.Scanner;

public class Program1 {
	//Print sum of n odd natural numbers   
    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in); 

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();   // suppose we take input 6
        
        //Using formula: sum=n^2   6^2
        int sum = n*n;

        System.out.println("The sum of the first " + n + " odd natural numbers is: " + sum);
    }
}