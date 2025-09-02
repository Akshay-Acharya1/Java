package Arrays;

import java.util.Arrays;   

public class MoveZeroToLeftSide {

	public static void main(String[] args) {
		
        int inputseq[] = {1, 2, 0, 5, 4, 6, 0, 2, 0, 0, 7};
        int result[] = new int[inputseq.length];   // creates new array of same size   purpose: to place non zero elemenets to the last position and decrease in this array
        
        int index = result.length - 1;   // create index vriable that contain last index of 2nd array. length of result array is 11 so, index= 11-1=10    so, 10 is last index of result

        // Put non-zero elements at the end           
        for (int i = inputseq.length - 1; i >= 0; i--) {    // our array start from last index so, i=10       reverse order
            if (inputseq[i] != 0) {                         // inputseq[10] !=0   it checks 7 is 0 or not 
                result[index] = inputseq[i];                // 10 = 7  
                index--;        //decrease the index
            }
        }

        // Remaining positions (from 0 to index) will be 0s by default in int array

        System.out.println("Output: " + Arrays.toString(result));
    }
}

/*  you given array with 11 elements
 *  1. We create a new array of same size
 
  Input: {1, 2, 0, 5, 4, 6, 0, 2, 0, 0, 7}
  
  result.length - 1  so,  11-1=10 --> Last index is 10
  
  We go backwards:

    7 → non-zero → put at result[10]

    0 → skip

    0 → skip

    2 → result[9]

    0 → skip

    6 → result[8]

    4 → result[7]

    5 → result[6]

    0 → skip

    2 → result[5]

    1 → result[4]
    
    Arrays.toString(result)    convert array called result to string
    
    Why Use It?
    If you try to directly print an array like this:
    System.out.println(result);
    
    You’ll get something like: 
    [I@4e50df2e
    This is just the memory reference, not the actual content.
    So, we use Arrays.toString() to convert the array into a human-readable string format.

    
 * 
 * 
 * 
 */

