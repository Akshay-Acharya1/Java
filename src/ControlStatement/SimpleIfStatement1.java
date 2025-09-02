package ControlStatement;

public class SimpleIfStatement1 {

	public static void main(String[] args) {
		
		int x=20;
		int y=20;
		int z=x+y;
		
		if(z>20) {  //true
			System.out.println("x+y is greater then 20");
		}
		if(z<10) {
			System.out.println("x+y is less then 10");
		}
		if(false) {
			System.out.println("Hello");
		}
		if(true) {
			System.out.println("Hi");
		}
		System.out.println("test");
				

	}

}
