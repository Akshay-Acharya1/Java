
public class ReverseDemo {

	public static void main(String[] args) {
		
		  String str= "keyboard";
		  char[] arr=str.toCharArray();
		  int left=0,right=arr.length-1;  

		  while(left<right)
		  {
		   char temp=arr[left];  // 0  7 
		   arr[left]=arr[right];
		   arr[right]=temp;

		   left++;
		   right--;
		}
		  System.out.println("reverse array is:"+new  String(arr));

	}

}
