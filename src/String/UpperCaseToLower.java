package String;

import java.util.Scanner;

public class UpperCaseToLower {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter UpperCase Letter: ");
		char UpperChar=sc.next().charAt(0);
		
		if(UpperChar >='A' && UpperChar <='Z')
		{
			char lowerCase =(char)(UpperChar+32);            // 'A' (65) → 'a' (97)
			System.out.println("LowerCase:" +lowerCase);
		} 
		else {
			System.out.println("The input is not an uppercase");
		}
		sc.close();

	}

}
