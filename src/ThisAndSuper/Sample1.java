package ThisAndSuper;

public class Sample1 {
	
	int RollNo=44;
	String name= "ketan";

	public static void main(String[] args) {
		
		Sample1 s1= new Sample1();
		
		//System.out.println(s1.RollNumber);
		//System.out.println(s1.name);
		s1.Demo();
	}
	
	public void Demo() {
		
		int RollNo=56;
		String name="Akshay";
		
		System.out.println(RollNo);
		System.out.println(name);
		
		//call global variable using this keyword in other method
		System.out.println(this.RollNo);
		System.out.println(this.name); 
	}

}
