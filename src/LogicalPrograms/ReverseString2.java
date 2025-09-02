package LogicalPrograms;
                     //reverse string using string buffer
public class ReverseString2 {

	public static void main(String[] args) {
		
		String str= "Akshay";
		//create object of stringBuffer class and initialize it value of str (which means "akshay" in this case)
		StringBuffer sb= new StringBuffer(str); 
		
		//reverse the string
		sb.reverse();
		
		//convert back to string
		String reversed=sb.toString();
		
		System.out.println("Reverse string: "+reversed);  //Print
		
	}

}

//This is simpler but uses extra memory (O(n)) for StringBuilder


/*      very short way
   
      String str = "Impetus";
      String reversed = new StringBuilder(str).reverse().toString();
      System.out.println("Reversed String: " + reversed);
   }
}

 */



