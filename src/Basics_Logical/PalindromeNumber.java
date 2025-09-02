package Basics_Logical;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		
		// 1234 - NP
		// 1221 - PN 1221 1221 -
		// dad             
		int OriginalNumber, sum, rem;  // OriginalNumber variable is for storing original number
		
		System.out.println("Enter a number");
		// taking number from user
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		OriginalNumber = num;
		
		for(sum=0; num>0; num=num/10) {   // s=0 12>0 
			
			rem =num%10;                  // rem=12%10 
			sum =sum*10+rem;              // 0=0*10+1=1
		}
		if(sum == OriginalNumber)  {
			
			System.out.println(OriginalNumber + " :is a palindrome number ");
		} else {
				System.out.println(OriginalNumber + " :is not a palindrome number ");
			}
				
		}

	}

//First elemnet and last element should be same
