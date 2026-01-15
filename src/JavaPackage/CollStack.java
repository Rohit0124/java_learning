package JavaPackage;

import java.util.Stack;

public class CollStack 
{
public static void main(String[] args)
{
	Stack<Integer> list = new Stack<Integer>();
	list.add(12);
	list.add(13);
	list.add(14);
	list.add(15);
	System.out.println(list);
	
	// delete elements in list.
	list.pop();
	System.out.println(list);
	
	// insert element in list
	list.push(16);
	System.out.println(list);
	
	
}
}
