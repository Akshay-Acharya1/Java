package Arrays;

public class MissingNumber {

	public static void main(String[] args) {
		
        int[] arr = {1, 2, 4, 5, 6};
        int n = arr.length + 1; // Because one number is missing

        // Sum of first n natural numbers
        int total = n * (n + 1) / 2;    

        // Sum of array elements
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }

        int missing = total - sum;
        System.out.println("Missing number is: " + missing);
    }
}


