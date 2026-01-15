package JavaPackage;

import java.util.Deque;
import java.util.LinkedList;

public class Coll_ArrayDeque {

	public static void main(String[] args)
	{
		Deque<String> deque=new LinkedList<String>(); 
		deque.offer("Shivam"); 
		deque.offer("Vimal"); 
	    deque.add("Mukul"); 
		deque.offerFirst("Jai"); 
		System.out.println("After offerFirst Traversal..."); 
		
		for(String s:deque)
		{ 
			System.out.println(s); 
		} 
	    deque.poll(); 
		System.out.println(deque);
		
		//deque.pollFirst();//it is same as poll() 
		deque.pollLast(); 
		System.out.println(deque);

//		System.out.println("After pollLast() Traversal..."); 
//		for(String s:deque){ 
//			 System.out.println(s); 
//		} 
	

	}

}
