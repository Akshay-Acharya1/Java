package Basics_Logical;

public class Armstrongnumber {

	public static void main(String[] args) {
		
		//123 = 1^3 = 1 2^3 = 8 3^3 = 27 = 36 -- Not Armstrong number
		//153 = 1^3 =1 5^3 = 125 3^3 = 27 = 153 -- Armstrong number
		
		int P,num,Sum,Rem;
		num = 153;
		P = num; //153
		
		for(Sum=0; num>0; num=num/10)
		{
			Rem = num % 10;
			Sum = Sum + Rem*Rem*Rem;
		}
		if(Sum==P)
			System.out.println("Armstrng number");
		else
			System.out.println("Not a Armstrng number");
	}

}
