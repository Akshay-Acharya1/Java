package String;

public class SentenceReversal {

	public static void main(String[] args) {
	    String input = "this is a sentence";
	    String[] words = input.trim().split("\\s+");
	    StringBuilder reversed = new StringBuilder();
	    
	    for (int i = words.length- 1; i >= 0; i--) {   //used for loop in reverse order
	        reversed.append(words[i]);   // append every words one by one to the reversed object of StringBuilder in reverse order & store in it
	        if (i != 0) {                //not after last word  
	            reversed.append(" ");    //space is added between the words, not after the last word
	        }
	    }

	    System.out.println("Reversed Sentence: " + reversed.toString());
	}
}


//append- join two characters or word
//