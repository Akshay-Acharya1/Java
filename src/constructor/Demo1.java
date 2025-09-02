package constructor;

public class Demo1 {
	
	String name;
	int rollNo;
	
	public static void main(String[] args)
	{

		Demo1 d1=new Demo1();
		Demo1 d2=new Demo1();
		
		System.out.println(d1.name+" "+d1.rollNo);
		System.out.println(d2.name+" "+d2.rollNo);
	}

}
