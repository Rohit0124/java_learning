package JavaPackage;

import java.util.LinkedHashSet ;

public class Coll_LinkedHashSet 
{
  public static void main(String[] args)
	{
	  LinkedHashSet <String> set = new LinkedHashSet <String>();      // create object of HashSet. it is similar to map().
		{
			set.add("Ravi");      // Adding object in arraylist
			set.add("Ravi");    
			set.add("Vijay");
			set.add("Ruvi");
			set.add("Ajay");
			System.out.println(set);
		}
		
	}
}
//it is preserved orderd list and it provide uniqueness(can't store duplicate elements)