package String;

public class TrimMethod {

	public static void main(String[] args) {
		
		StringBuilder concatenated = new StringBuilder();
		concatenated.append("Hello ").append("World ");  //append method used to co

		System.out.println("Without trim: " + concatenated); // "Without trim: Hello World "
		System.out.println("With trim: " + concatenated.toString().trim()); // "With trim: Hello World"


	}

}

/* trim() method removes any leading and trailing whitespace from the string. 
  it ensures that there are no extra spaces at the end of the concatenated string.
  
  append method of StringBuilder class used to add each word followed by a space to the concatenated object.
  
  toString method used to convert StringBuilder object to string


*/