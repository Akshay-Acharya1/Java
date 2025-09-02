package Polymorphism;

public class MethodOverloading1 {
	//method overloading is the example of compile time polymorphism

	public static void main(String[] args) {
		
		MethodOverloading1 obj=new MethodOverloading1();
		
		obj.m1(30, "java");
		obj.m1("Automation");
		obj.m1("java", 20);
		MethodOverloading1.m1(20);
		

	}
	
	public void m1() {
		System.out.println("Zero input parameter");
	}
	public static void m1(int i) {
		System.out.println("1 input integer parameter");
	}
	public void m1(String i) {
		System.out.println("1 input string parameter");
	}
	public void m1(String k, int i) { 
		System.out.println("2 input parameter");
	}
	public void m1(int i, String k) {	
		System.out.println("Two input parameter int and string");
		
	}
}   
