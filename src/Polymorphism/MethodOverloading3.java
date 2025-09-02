package Polymorphism;

public class MethodOverloading3 {

	public static void main(String[] args) {
		
		//Automatic promotion	
		
		MethodOverloading3 m3= new MethodOverloading3();
		
		//m3.demo1(10);  //call integer input parameter method
		m3.demo1('A');  // there is not character type of method present in class but integer typed value is present so it can promote in int type so it can initialize & call int type of method 
		m3.demo1(49.3d); // call double input parameter
		

	}
	public void demo1() {
	     System.out.println("o input parameter");
	}
	//public void demo1(int i) {
		//System.out.println("int input parameter");
	//}
	public void demo1(double i) {
		System.out.println("double input parameter");
	}
	//public void demo1(float i) {
		//System.out.println("float input parameter");
	//}

}

// Automatic promotion
//if any types of parameterized method is not present in class then it automatically promote (call) in another type and initialize value and call in another type
// iss program me character ka promotion int type value me ho raha 

/*  byte->short ->
 *                ->int -> long -> float -> double
 *         char ->
 */



