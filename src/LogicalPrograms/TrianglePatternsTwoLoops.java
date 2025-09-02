package LogicalPrograms;

public class TrianglePatternsTwoLoops {

	public static void main(String[] args) {
		
		int n=5;  //no.of rows
		
		// 1. simple Trangle pattern
		System.out.println("Simple Triangle Pattern:");
		for(int i=1; i<=n;i++)
		{
			System.out.println("* ".repeat(i));
		}
		
		// 2. Inverted Triangle Pattern
		System.out.println("\nInverted Triangle Pattern:");
		for(int i=n; i>=1; i--) {
			System.out.println("* ".repeat(i));
		}
		
		// 3. Right-Aligned Triangle Pattern
		System.out.println("\nRight-Aligned Triangle Pattern:");
		for(int i = 1; i <= n; i++) {
		System.out.print(" ".repeat(n - i));  //for printed spaces tringle
		System.out.println("* ".repeat(2*i-1));
		}
		
	}	

}

//repeat(i) is a method available since Java 11 which repeats the string * i times. 