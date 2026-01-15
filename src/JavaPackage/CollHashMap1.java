package JavaPackage;

import java.util.HashMap;

public class CollHashMap1 
{
		   public static void main (String[]args)
		   {
			   HashMap<String,Integer> map = new HashMap<>();
			   System.out.println(map.put("Amit", 1));
			   System.out.println(map.put("Vishal", 2));
			   System.out.println(map.put("Vineet", 3));
			   System.out.println(map.put("Amar", 4));
			   System.out.println(map.put("Badal", 5));
			   
			   System.out.println(map);
			  
			   System.out.println(map.remove("Amar"));
			   System.out.println(map.containsValue(2));
			   System.out.println(map.containsKey("Amit"));
			   System.out.println(map.size());
			   System.out.println(map.get("Amar"));   // if not exist then- null.
			   System.out.println(map.keySet());     // only print keys.
			   System.out.println(map.values());     // it print only vakue
			   System.out.println(map.isEmpty());
			   System.out.println(map);
		   }

}
