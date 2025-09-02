package LogicalPrograms;

public class SubstringGenerator {

	public static void main(String[] args) {
		
		SubstringGenerator.getSubstring("akshay");

	}
	
	public static void getSubstring(String str)               //why use static? make this method static, then we can directly call by classname  //getSubstring() method create krte hai jiske ander two for loop lenge   // iss method me one input parameter create krte hai jo ki string hogi and usme string pass krte hai call krte smay method ko 
	  
	{
		for(int i=0;i<=str.length();i++)                                 //string ki indexing start hoti hai 0 se
		{
			for(int j=i+1;j<=str.length();j++)
			{
				System.out.println(str.substring(i, j));
			}
			//System.out.println(str.substring(",");
		}
	}

}
