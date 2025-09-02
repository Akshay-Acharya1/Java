package Arrays;

import java.util.Arrays;

public class MoveZeroToRightSide {

	public static void main(String[] args) {
		
		int inputseq [] = {1,2,0,5,4,6,0,2,0,0,7};
		// Exp o/p - 1,2,5,4,6,2,7,0,0,0,0
		
		int nonZeroCount = 0;
		int Newarray[] = new int[inputseq.length]; //create new array with same size of first array
		
		for(int num:inputseq)
		{
			if(num!=0) {   // 1!=0 --> flase true
				
				Newarray[nonZeroCount] = num;
				nonZeroCount++;
			}
		}
		String Str = Arrays.toString(Newarray);
		System.out.println(Str);
	}

}
