package Arrays;

import java.util.HashSet;

public class MissingNumber2 {

	public static void main(String[] args) {
		
		int arr[] = {0, 1, 3, 4, 7, 8,10,13,18}; // Input array
		
		// HashSet<Integer> hs = new HashSet<>(); // HashSet to store array elements (unique)
		HashSet<Integer> hs = new HashSet<Integer>();
		
		// Add all elements of the array to the HashSet
		for (int num : arr) {
		hs.add(num);
		}
		
		// Calculate the range based on the largest number in the array
		
		int max = arr[arr.length - 1]; // Largest number in the array
		System.out.print("The missing numbers are: ");
		
		// Iterate through the range and check for missing numbers
		for (int i = 0; i <= max; i++)
		{
			if (!hs.contains(i)) {
				System.out.print(i + " "); // Print missing numbers
			}
		}

	}

}
