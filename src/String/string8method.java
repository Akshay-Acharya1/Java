package String;

public class string8method {
	//firstmethod CHARAT
		// SeCONED METHOD LENGTH
		public static void main(String[] args) {

			String S1= "Automation";//0123456789
			//System.out.println(S1.charAt(19));// out of bound index
			System.out.println(S1.charAt(4));
			System.out.println(S1.charAt(8));
			System.out.println(S1.length()); // length
			
			// Equals concepts
			String S2 ="Test";
			String S3 ="Java";
			String S4 ="Test";
			String S5 =new String("Test");
			System.out.println(S2.equals(S3)); //false
			System.out.println(S2.equals(S4)); //true
			System.out.println(S2.equals(S5)); //true
			
			//ISEmpty Methods
			
			String S6 ="Java";
			String S7=" ";
			System.out.println(S6.isEmpty());
			System.out.println(S7.isEmpty());
			System.out.println(S7.isEmpty());
			
			
			String S8 =null;
			System.out.println(S8.isEmpty());
			
			//Replace
			
			String S9 ="Java";
			System.out.println(S9);
			System.out.println(S9.replace('a', 'b'));
			System.out.println(S9.replace('J', 'F'));
			System.out.println(S9);
			

			//Split
			
			//System.out.println(S7.isEmpty());
			String Str ="Hii good evening";
	        String arr[]=Str.split("");
	       // System.out.println(arr);
	       for(int i=0;i<arr.length;i++) {
	        System.out.print(arr[i]);
	        }
	        String arr1[]= Str.split("i");
	    	
	       for(int i=0;i<arr1.length;i++) {
	           System.out.print(arr1[i]);
	             }
	       System.out.println("");
	       for(String str : arr) {
	    	   System.out.println(str);
	      }
	       int [] number = {1,2,4,5,6,7};
	       int sum=0;
	       for(int num :number) {
	    	   sum+=num;
	       }
	     System.out.println(sum);
	}
}


