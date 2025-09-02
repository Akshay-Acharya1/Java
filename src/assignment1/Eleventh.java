package assignment1;

public class Eleventh {
	//write java method to find average of three number
	
	public float avg(float num1, float num2, float num3) {
		float add=(num1+num2+num3)/3;
		float div=add/3;
		return add;		
	}

	public static void main(String[] args) {
		
		Eleventh e=new Eleventh();
		float avgvalue;
		avgvalue=e.avg(20,40,60);
		System.out.println(avgvalue);

	}

}
