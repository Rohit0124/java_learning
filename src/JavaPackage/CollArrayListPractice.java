package JavaPackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class CollArrayListPractice 
{
		public static void main(String[] args) 
		{
			ArrayList<String> list = new ArrayList<>();  
			list.add("Rohit");                 // Adding object in arraylist
			list.add("Aman");
			list.add("Akash");
			list.add("Ajay");
			list.add("Aman");
			System.out.println(list);
			
			// changing the element
			list.set(2, "Badal");              //set elements according to index
			System.out.println(list);
			
			list.remove(2);
			System.out.println(list);
			
			// Add new element.
			list.add(3,"Vikash");  
			System.out.println(list);
			   
			// Arrange in order
		    Collections.sort(list);            
			System.out.println(list);
			
		    // clear arraylist
			list.clear();
			System.out.println("Clear list: "+list);
			
			
       }
}
