package LogicalPrograms;
                           /* compare first and last digit */
import java.util.Scanner;

public class CompareDigits {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter three digit number");
		int num=sc.nextInt();    // Example: 121
		
		int FirstDigit = num/100;    // 123/100=1
		int LastDigit = num%10;      // 100%10=3
		
		if(FirstDigit == LastDigit)
		{
			System.out.println("True");
		} else {
			System.out.println("False");
		}

	}

}


/* Given any three digit number and you have to compare first digit equal to last digit and if yes then true otherwise false */