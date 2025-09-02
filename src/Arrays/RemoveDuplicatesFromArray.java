package Arrays;

import java.util.LinkedHashSet;

public class RemoveDuplicatesFromArray {

	public static void main(String[] args) {
		
		String[] words = { "Java", "Python", "Java", "C++", "Python", "Java" };
		
		LinkedHashSet<String> uniqueWords = new LinkedHashSet<>();
		for (String word : words) {
		uniqueWords.add(word);
		}
		System.out.println("Array without duplicates: " + uniqueWords);

	}

}
