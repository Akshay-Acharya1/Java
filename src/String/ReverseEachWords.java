package String;

public class ReverseEachWords {
                                     
	public static void main(String[] args) {
		// output: I ma erawtfos retseT
		
		String input= "I am software Tester";	
		String output= ReverseWords(input);
		System.out.println("Output: "+output);

	}
	public static String ReverseWords(String sentence)
	{
		String[] words=sentence.split(" ");
		StringBuilder result=new StringBuilder();	
		
		for(String word:words)
		{	
		StringBuilder reversed= new StringBuilder(word);
		result.append(reversed.reverse().toString()).append(" ");
		}
		
		return result.toString().trim();
	}
}

/* split(" ") - The sentence is broken into individual words using " " as the separator
 * reversed.reverse() - reverse the string (words) like am - ma and software - erawtfos (reverse word by word because of loop)
 * toString() - Converts the StringBuilder object back to a regular String
 * .append(" ") - Adds a space after the reversed word.
 * trim() - removes any extra space at the end.
 */

