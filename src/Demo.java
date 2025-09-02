import java.util.Arrays;

public class Demo {
                        //program 2nd highest number
	
	public static void main(String[] args) {
		
		int[] arr= {10,30,1,40,50};
		
		int first= Integer.MIN_VALUE;
		int second= Integer.MIN_VALUE;
		
		for(int num:arr)
		{
			if(num>first)  // 10>-2147483648 true  30>10 true  1>30 false  40>30 true 
			{
				second=first; //second=-2147483648  10  30
				first=num;    //first=10  30   40
			}
			else if(num>second && num!=first)  //1>-2147483648 && 1!=30 true
			{
				second=num; // second=1
			}
			System.out.println("Second highest no:"+second);
		}
		
	}
}

	