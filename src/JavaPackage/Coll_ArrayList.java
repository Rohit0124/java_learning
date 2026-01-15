package JavaPackage;

import java.util.ArrayList;
import java.util.Collections;

public class Coll_ArrayList {

	public static void main(String[] args) 
	{
		ArrayList<String> list = new ArrayList<>();     // Creating arraylist
		list.add("Ravi");                 // Adding object in arraylist
		list.add("Vijay");
		list.add("Ruvi");
		list.add("Ajay");
		System.out.println(list);
		
//		changing or update the element
		list.set(2, "Badal");              //set elements according to index
		System.out.println(list);

//		Traversing list through for-each loop
		for (String n : list) {
			System.out.println(n);
		}
	
//		Sorting the list
		Collections.sort(list);            // add element in last
		System.out.println(list);

//      Removing specific element from arraylist
		list.remove("Ruvi");               // remove any element in arraylist
		System.out.println(list);

//		Removing element on the basis of specific position
		list.remove(2);                     // remove any element by index
		System.out.println(list);

		ArrayList<String> list2 = new ArrayList<>();
		list2.add("Vikas");
		list2.add("Unnati");
		list2.add("Pragati");
		list2.add("Shanti");
		list2.add("Ravi");
		System.out.println(list2);
		
//		Adding new elements to arraylist
		list.addAll(list2);                  // combine/add whole arraylist to another.
		System.out.println(list);
		
//      Removing all the new elements from arraylist
		list.removeAll(list2);              // remove full arraylist & duplicat also
		System.out.println(list);
		
//		System.out.println(list.size());        // find the size of array list
		
//		Removes all of the elements from this list
		list.clear();             // clear all elements in arraylist
		System.out.println(list);
		
		System.out.println(list.isEmpty());    // check empty or not

	}

}