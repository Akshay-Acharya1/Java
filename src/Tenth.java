
public class Tenth {
	// write java method to print smallest number among three number
	
	public void smallest(int num1, int num2, int num3) {
		if(num1<num2 && num1<num3) {
			System.out.println(num1 + " is smallest");
		}
		else if(num2<num1 && num2<num3) {
			System.out.println(num2 + " is smallest");
		}
		else {
			System.out.println(num3 + " is smallest"); 
		}
	}

	public static void main(String[] args) {.
		
		Tenth t=new Tenth();
		t.smallest(40,20,30);

	}

}
