package List;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList1 {

	public static void main(String[] args) {
		
		//Array
	/*	int arr[]=new int[10];  //Static + samilar data type 
		
		arr[0]=10;
		arr[1]=20;                                              */
		
		ArrayList al=new ArrayList();     // Dynamic  + non similar data type
		
		ArrayList<Integer> al1= new ArrayList<Integer>();   // created object of static typed ArrayList in which 
		//contain only integers values only                    
		
		// 1. Add() --> this method used to add or insert value in ArrayList
		
		al.add(20);
		al.add(30);
		al.add("Java");
		al.add(true);
		al.add(20.2f);
		al.add('A');
		al.add(null);
		
		System.out.println(al);
		
		// 2.size --> return the number of element in arraylist
		System.out.println(al.size());  //7
		
		//3. remove
		System.out.println(al.remove(2));  // "java" element removed
		
		al.add("automation");              // Added "Automation" at index 6
		
		System.out.println(al);
		
		System.out.println(al.get(6));
		
		//4.Contains() - Returns true if the list conatins the specified element
		
		System.out.println(al.contains(20));  //true
		System.out.println(al.contains(200));  //false
		System.out.println(al.contains('A'));  //true
		
		//5. get() method retrives the element
		System.out.println(al.get(2));
		System.out.println(al.get(6));
		
		//5. set() method replace or change the value
		al.set(6,"Ruby");
		System.out.println(al);      
		
		al.set(1,2000);
		System.out.println(al);
		
		//6. isEmpty()
		System.out.println(al.isEmpty());
		
		//Read/Print the data from the given ArrayList
		
		//By using simple for loop
		for(int i=0 ; i < al.size(); i++)
		{
			System.out.println(al.get(i));
		}
		
		System.out.println();     //for space between below ArrayList and above Arraylist values
		
		//By using Advanced for loop(for each loop)
		for(Object obj:al) {
			System.out.println(obj);
		}
		
		System.out.println();
		
		//by using Iterator
		Iterator it = al.iterator();               // create object of Iterator
		while(it.hasNext()) {                      // hasNext method is used to call obj reference
		System.out.println(it.next());             // next method in print method to print ArrayList values
		}
		
		System.out.println();
		
		Iterator obj = al.iterator();            //again created 2nd object of Iterator claas and read data
		while(obj.hasNext()) {                            
		System.out.println(obj.next());                  
		}


	}

}
