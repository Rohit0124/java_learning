package JavaPackage;

import java.util.ArrayDeque;

public class CollArrayDeque 
{
  public static void main(String[] args)
  {
	  ArrayDeque<Integer> list = new  ArrayDeque<>();
	  
	  list.add(20);
	  list.add(21);
	  list.add(22);
	  list.add(22);
	  list.add(23);
	  list.add(24);
	  list.add(25);

      System.out.println(list);   
      
      list.size();
      System.out.println(list);   
  }
}
