package JavaPackage;

import java.util.LinkedList;
import java.util.Queue;

public class CollQueue 
{
  public static void main(String[] args)
  {
	  Queue<Integer> list = new LinkedList<Integer>();
	   
	   list.offer(12);
	   list.offer(14);
	   list.offer(16);
	   list.offer(18);
	   System.out.println(list);
	   
	   // add in rear/last
	   list.add(20);
	   System.out.println(list);
	   
	   // delete in front
	   list.poll();
	   System.out.println(list);
	   
	   // remove element
	   list.remove(18);
	   System.out.println(list);
	   
	   // insert element
	   list.offer(21);
	   System.out.println(list);
	   
	   // the head of this queue,or returns null if this queue is empty.
	   list.peek();
	   System.out.println(list);
	   
	 
  }
}
