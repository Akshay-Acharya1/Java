package String;

public class SentenceReversal2 {

    public static void main(String[] args) {
        String input = "this is a sentence";

        String reversed = reverseWords(input);
        System.out.println("Reversed Sentence: " + reversed);
    }

    public static String reverseWords(String sentence) {
        String[] words = sentence.trim().split("\\s+"); // Split by spaces
        StringBuilder reversed = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);

            if (i != 0) {
                reversed.append(" ");
            }
        }

        return reversed.toString();
    }
}
