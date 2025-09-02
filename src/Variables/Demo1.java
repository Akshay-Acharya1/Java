package Variables;

public class Demo1 {

	public static void main(String[] args) {
		
		// variables declaration rules
		
		
		// 1. Must not begin with digit or number
		// 2. White space are not allowed
		// 3. should not be keyword
		// 4. duplicate variable are not allowed
		
		// 1. Variable  declaration (allocating/reserving memory) 
		
		// Syntax --> DataType VariableName;
		
		String FirstName; //collection of char
		
		int RollNumber;
		
		// 2. Variable initialization (Assigning or inserting value)
		
		// Variable --> VariableName = VariableValue;
		
		FirstName= "Akshay";
		RollNumber= 19;
		
		// 3. usage
		
		System.out.println(FirstName);   //Akshay
		System.out.println(RollNumber);  // 19

	}

}
