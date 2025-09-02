package Arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSumFinder {

	public static void main(String[] args) {
		
		int[] arr= {6, 8, 11,6, 7, 18};
		int target=17;
		
		//We create HashMap for storing data in key value pair. key as a element and value as a index of that element
		Map<Integer, Integer> map= new HashMap<>();
		
		//Loop through the array
		for(int i=0;i<arr.length;i++)   
		{
			int complement=target-arr[i];      //Calculate the complement
			
			// Check if complement exists in map
			if (map.containsKey(complement)) {   
				
				// If match found, print indices and return
				System.out.println("Indices: " + map.get(complement) + " and " + i);
				System.out.println("Values: " + complement + " + " + arr[i] + " = " + target);
				return;
			}
			map.put(arr[i], i);
		}
		System.out.println("No pair found with the given sum.");

	}

}

//Problem: Given an array {6, 8, 11, 6, 7, 18} and a target sum 17, write a Java program to find the indices of any two elements whose sum equals the target.
