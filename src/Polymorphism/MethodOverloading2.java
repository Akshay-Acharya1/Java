package Polymorphism;

public class MethodOverloading2 {

	public static void main(String[] args) {
		
		MethodOverloading2 a=new MethodOverloading2();
		
		a.addition(20,30);
		a.addition(20, "java");
		a.addition(10, 20, "java");

	}
	public void addition(int i, int j) {
		int add=i+j;
		System.out.println(add);
	}
	public void addition(int i, String k) {
		System.out.println(i+k);
		System.out.println("Two input parameter");
		
	}
	public void addition(int i, int j, String k) {
		System.out.println(i+j+k);  // 10+20=30  30+java=30java
		System.out.println(k+i+j);  // java+10=java10  java10+20=java1020   - //after addition with string java10 considered as string so addition of java10+20 is java1020
		System.out.println("Three input parameter");
		
	}

}
