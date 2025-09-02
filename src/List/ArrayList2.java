package List;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayList2 {

	public static void main(String[] args) {
		
		ArrayList AL1 = new ArrayList();  //Default size of arraylist is 10   //Dynamic + heterogeneous type
		
		AL1.add(200);       //0
		AL1.add("Akshay");  //1
		
		ArrayList<Integer> AL2 = new ArrayList<Integer>();  //static + homo
		
		AL2.add(100);
		//AL2.add("Akshay");
		
		LinkedList LL1 = new LinkedList();
		LL1.add('B');
		LL1.add("Java");
		
		System.out.println(LL1);
			
				
				
		
		
	}

}
