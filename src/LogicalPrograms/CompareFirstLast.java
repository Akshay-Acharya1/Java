package LogicalPrograms;
                    /* compare first and last digit for Any-Length Number/string */
import java.util.Scanner;

public class CompareFirstLast {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter any number: ");
		String num= sc.nextLine();   // Read as String
		
		char firstDigit= num.charAt(0);
		char lastDigit= num.charAt(num.length()-1);
		
        if (firstDigit == lastDigit) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }

	}

}

/* Treating input as a String allows you to directly access the first and last character using charAt(0) and charAt(length - 1).

No need to do digit math (division, modulo) when number size is unknown. */