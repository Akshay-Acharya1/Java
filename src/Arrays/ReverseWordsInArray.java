package Arrays;

public class ReverseWordsInArray {

	public static void main(String[] args) {
		
		String[] words = { "Java", "Python", "C++", "Ruby" };
		
		for (int i = 0; i < words.length; i++) {
			words[i] = new StringBuilder(words[i]).reverse().toString();
			}
		
			System.out.println("Reversed words: " + String.join(", ", words));
	}

}
