package String;

public class ConcatenateStringA {

	public static void main(String[] args) {
		
		String[] words = {"Hello", "World", "Welcome", "To", "Java"};
		
		// Concatenate elements
		StringBuilder concatenated = new StringBuilder(); //create object of StringBuilder named concatenated. StringBuilder is used for efficiently concatenating strings.
		
		// For Loop to Concatenate Elements:
		for(String w : words) {     // Iterates through each element (w) in the words array.
			concatenated.append(w).append(" ");   //Uses the append method of StringBuilder to add each word followed by a space to the concatenated object.
			}
		System.out.println(concatenated);


	}

}
