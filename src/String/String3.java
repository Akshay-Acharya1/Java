package String;
                                // Basic Operations on String Arrays
public class String3 {

	public static void main(String[] args) {
		
		// Declare and initialize a string array 
		String[] fruits = {"Apple", "Banana", "Cherry", "Date", "Elderberry"};
		
		// Print all elements in the array
		for(String fruit: fruits) {
			System.out.println(fruit);
		}
		
		// For space
		System.out.println();
		
		// Access a specific element
		System.out.println("First fruit is: "+fruits[0]);
		
		// Modify an element
		fruits[1]= "Mango";
		System.out.println("Modified fruit is: "+fruits[1] );

	}

}
