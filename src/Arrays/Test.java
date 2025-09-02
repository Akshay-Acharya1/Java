package Arrays;

public class Test {

	public static void main(String[] args) {
		
		//dataType variablename []= new dataType[size];
		int arr [] = new int[5];  //5 array size
		
		//Array initialization
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 10;
		arr[3] = 20;
		arr[4] = 10;
        //arr[5] = 20;
		
		System.out.println(arr[0]);  //10
		System.out.println(arr[1]);  //20
		System.out.println(arr[5]);  //it will gives ArrayIndexOutOfBoundsException 

	}

}


/*     Array declaration syntax:
 *     dataType variablename [] = new dataType[size];
 *     or
 *     dataType [] variablename = new dataType[number];
 * 
 */
