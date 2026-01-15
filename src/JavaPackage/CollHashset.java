package JavaPackage;

import java.util.HashSet;

public class CollHashset 
{
public static void main(String[] args)
{

	HashSet<String> set = new HashSet<String>();      // create object of HashSet. it is similar to map().
	{
		set.add("Rohit");      // Adding object in arraylist
		set.add("Vivek");    
		set.add("Vinod");
		set.add("Anand");
		set.add("Abhay");
		System.out.println(set);
		
		set.remove("Anand");
		System.out.println(set);
		
		set.contains("Abhay");
		System.out.println(set); 
	}
}
}
