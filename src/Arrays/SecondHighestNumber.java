package Arrays;

import java.util.Arrays;

public class SecondHighestNumber {

	public static void main(String[] args) {
		
		// Input array with duplicate elements
		int arr[] = { 1, 2, 355, 646, 646, 22, 4444, 4444 };

		// Check if the array has at least two distinct numbers
		if (arr.length < 2) {
		System.out.println("Array must have at least two distinct numbers.");
		return;
		}
		
		// Sort the array in ascending order
		Arrays.sort(arr);
		
		// Initialize the second highest variable
		int secondHighest = -1;
		
		// Traverse the sorted array from the second last element to find the second highest
		for (int i = arr.length - 2; i >= 0; i--) {
		if (arr[i] != arr[arr.length - 1]) { // Check for a number different from the highest
		secondHighest = arr[i];
		break; // Exit loop once the second highest is found
		}
		}
		System.out.println(secondHighest);
		
		// Print the result
		if (secondHighest != -1) {
		System.out.println("The second highest number is: " + secondHighest);
		} else {
		System.out.println("No second highest number found. All numbers might be the same.");
		}

	}

}
