package JavaPackage;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Scanner;

public class CollHashMap 
{
   public static void main(String[]args)
   {
	   HashMap<String,Integer> map = new HashMap<>();
       Scanner r = new Scanner(System.in);
       
       for(int i = 0; i<3; i++)
       {
    	   String a = r.nextLine();
    	   Integer b = r.nextInt();
    	   map.put(a, b);
    	
       }
	   for(Entry<String, Integer> m: map.entrySet())
	   {
		   System.out.println(m.getKey()+" " );
	   }
   }
}











//map.put("Rohit", 1);
//map.put("Vivek", 2);
//map.put("Aman", 3);
//map.put("Aman", 4);
//
//System.out.println(map);
//
//
//System.out.println( map.containsKey("Aman"));
//System.out.println( map.containsValue(5));
//System.out.println( map.get("Aman"));
//System.out.println( map.remove("Vivek"));
//System.out.println(map);
//System.out.println();