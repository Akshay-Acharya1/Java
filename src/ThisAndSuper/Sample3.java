package ThisAndSuper;

public class Sample3 extends Sample2 
{
	
	int RollNo=33;
	String name= "Selenium";
	
	public static void main(String args[]) {
		
		Sample3 s3= new Sample3();
		s3.Demo();	
	}
	public void Demo() {
		
		int RollNo=2000;
		String name="java";
		
		System.out.println(RollNo);  //2000
		
		System.out.println(this.RollNo);  //33
		System.out.println(super.RollNo); //3000
		
		System.out.println(name);  //java
		
		System.out.println(this.name);  //selenuum
		System.out.println(super.name); //Automation
		
	}

}
