package Basics_Logical;

public class Fibonaccisseries {

	public static void main(String[] args) {
		
		//FS = Next number is the sum of previous two numbers
		//0,1,1,2,3,5,8,13,21,34,55,......
		
		int a=-1,b=1,c;
		
		for(int i=1;i<=10;i++) {
		c=a+b;                     //c=-1+1=0 0=1+0=1 1=0+1=1 1=1+1=2 2=1+2=3 3=2+3=5 5=3+5=8
		System.out.print(c+" ");
		a=b;    //a=1 a=0 a=1 a=1 a=2 a=3 a=5
		b=c;    //b=0 b=1 b=1 b=2 b=3 b=5 b=8
		}

	}

}
