package Inheritance_SingleLevel;

public class Son extends Father {  // extends keyword are used to inheritate properties (methods & variables) of parent class into child class
	
	public void Bike() {
		System.out.println("Bike - Fz");
	}

	public static void main(String[] args) {
		
		Son s1 = new Son();  // Creating object of chid class to call all methods
		
		s1.Bike();
		s1.Car();
		s1.Home();
		s1.Money();

	}

}
