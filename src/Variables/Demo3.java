package Variables;

public class Demo3 {

	public static void main(String[] args) {
		
		// variable declaration
		// Syntax --> DataType VariableName;
		
		String InstituteName;
		String CourseName;
		String FirstName;
		String LastName;
		String EmailId;
		int passoutyear;
		int RollNum;
		char StudentGrade;
		double StudentPercent;
		
		// Variable initialization
		// Syntax --> VariableName = value;
		
		InstituteName= "velocity";
		CourseName= "Soft testing";
		FirstName= "Akshay";
		LastName= "Acharya";
		EmailId= "akshayacharya487@gmail.com";
		passoutyear= 2022;
		RollNum= 20;
		StudentGrade= 'A';
		StudentPercent= 80.4;
		
		// Usage
		// Print concatenation
		
		System.out.println("Institute name:"+InstituteName);
		System.out.println("course name:"+CourseName);
		System.out.println("First name:"+FirstName);
		System.out.println("Last name:"+LastName);
		System.out.println("Email id:"+ EmailId);
		System.out.println("year of passout:"+passoutyear);
		System.out.println("Roll number of studnent:"
				+RollNum);
		System.out.println("grade of student:"+StudentGrade);
		System.out.println("percent of student"+StudentPercent);

		
	}

}
s