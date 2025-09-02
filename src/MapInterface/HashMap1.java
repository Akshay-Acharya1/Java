package MapInterface;

import java.util.HashMap;

public class HashMap1 {

	public static void main(String[] args) {
		
		HashMap<Integer,String> HM1 =new HashMap<Integer,String>();
		
		//Add elementin in hashmap structure: put method
		HM1.put(1000, "Akshay");                 // 1000 is key and "Akshay" is value
		HM1.put(1001, "ankit");
		HM1.put(999, "Rahul");
		HM1.put(1002, "Abhi");
		
		System.out.println(HM1);
		
		// get
		System.out.println(HM1.get(999));
		System.out.println(HM1.get(1000));
		
		//containsKey & containsValue
		System.out.println(HM1.containsKey(1002));
		System.out.println(HM1.containsKey(1001));
		
		System.out.println(HM1.containsValue("Rahul"));
		System.out.println(HM1.containsValue("Rahul2"));
		
		System.out.println();
		//read data (iterate) uding advanced for loop
		for(Object obj:HM1.values())
			System.out.println(obj);
	}
	
	

}

/* HashMap is a class and implemented by map interface.  */