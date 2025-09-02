package LogicalPrograms;
//reverse Whole string using charArray and two pointer
public class ReverseString {

	public static void main(String[] args) {

		String str= "Akshay ach";
		char[] charArray= str.toCharArray();  //created char array object called charArray and convert string to char array for reverse because string is immutable and cannot change the value
		int left=0, right= charArray.length-1;  //initialize two pointer for swapping two characher. left start at first charaster & right start at last index means character

		//swap character from both end
		while(left<right)
		{
			char temp= charArray[left];
			charArray[left]= charArray[right];
			charArray[right]= temp;

			left++;
			right--;
		}                             // The loop swaps characters at left and right indices until they meet in the middle.
		System.out.println("reverse string: " + new String(charArray));  //modified character array is converted back to a string.

	}   // This closes main method

}       // This closes class


// Problem 2: Reverse String without using inbuilt methods like reverse() 

/* so we are converting string to charArray to modify and perfom operation on that string
 * And Taking 2 pointer variables to swapapping the character
 */


