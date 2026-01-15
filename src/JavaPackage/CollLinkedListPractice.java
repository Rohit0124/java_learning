package JavaPackage;

import java.util.LinkedList;

public class CollLinkedListPractice 
{
	public static void main(String[] args) 
	{
		LinkedList<String> list = new LinkedList<String>();
		list.add("Kamal");
		list.add("Ankur");
		list.add("Ravi");
		list.add("Vijay");
		list.add("Vinay");
		list.add("Ravi");
		System.out.println(list);
		
		// Adding an element at the first position
		list.addFirst("Dipak");
		System.out.println(list);

		// Adding an element at the last position
		list.addLast("Shiva");
		System.out.println(list);

		// Removing first element from the list
		list.removeFirst();
		System.out.println(list);

		// Removing first element from the list
		list.removeLast();
		System.out.println(list);
		
		list.remove("Vijay");
		System.out.println(list);
		
		// int indexOfVijay = ;
		System.out.println("indexOf Vinay: "+list.indexOf("Vinay"));       
		System.out.println("If Not Exist: "+list.indexOf("Amar"));         // if element. not exit it print -1.
		
	
		System.out.println(list.get(3));             // get any element by index.
		System.out.println(list.offer("Ravi"));
		System.out.println(list.peekFirst());         // it point 1st & last element.
	   
		
		
	}
}
