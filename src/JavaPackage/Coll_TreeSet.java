package JavaPackage;

import java.util.TreeSet;

public class Coll_TreeSet
{
	public static void main(String[] args)
	{
		TreeSet<String> tr = new TreeSet<String>();      // create object of TreeSet. it is similar to map().
		{
			tr.add("Ravi");      // Adding object in list.
			tr.add("Ravi"); 
			tr.add("Harsh");
			tr.add("Vijay"); 
			tr.add("Rohit");
			tr.add("Ajay");
			System.out.println(tr);
		}
		
	}
}

// it is preserved ascending ordered in list.
// it also provide uniqueness means(can't store duplicate elements).