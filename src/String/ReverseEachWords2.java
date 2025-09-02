package String;
                                 //Reverse Each Word (simple way) without using function
public class ReverseEachWords2 {

	public static void main(String[] args) {
		
        String input = "I am software tester";
        String[] words = input.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            StringBuilder reversed = new StringBuilder(word);
            result.append(reversed.reverse().toString()).append(" ");
        }
        System.out.println("Output: " + result.toString().trim());
	}

}


