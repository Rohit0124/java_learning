package JavaPackage;

import java.util.ArrayList;
import java.util.*;

public class StackArray
{
	static class Stack
	{
		 static ArrayList<Integer> list = new ArrayList<Integer>();
		  public static boolean isEmpty1()
		  {
			  return list.size() == 0;
		  }
		  
		  //push
		  public void push(int data)
		  {
			  list.add(data);
		  }
		  
		  // pop
		  public static int pop()
		  {
			  if(isEmpty1())
			  {
			 return 0-1;
		     }
		  int top = list.get(list.size()-1);
		  list.remove(list.size()-1);
		  return top;
	}

		public static int peek() 
		{
			if(isEmpty1())
			{
				return -1;
			}
			return list.get(list.size()-1);
		}
	}

	  public static void main(String[] args)
	  {
	  	Stack s = new Stack();
	  	s.push(1);
	  	s.push(2);
	  	s.push(3);
	  	s.push(4);
	  	s.push(5);
	  	
	  	while(!s.isEmpty1())
	  	{
	  		System.out.println(s.peek());
	  		s.pop();
	  	}
      }
}






