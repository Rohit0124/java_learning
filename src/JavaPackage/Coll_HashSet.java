package JavaPackage;

import java.util.HashSet;

public class Coll_HashSet 
{
public static void main(String[] args)
{
	HashSet<String> set = new HashSet<String>();      // create object of HashSet. it is similar to map().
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
// it is unorderd list and it provide uniqueness(can't store duplicate elements)