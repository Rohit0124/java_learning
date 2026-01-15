package JavaPackage;

import java.util.TreeMap;

public class CollTreeMap 
{
  public static void main(String[] args)
  {
	  TreeMap<String,Integer> map = new TreeMap<>();   
	  System.out.println( map.put("Mango", 1) );   // keyswise sorting & ordered.
	  System.out.println( map.put("Apple", 2) );
	  System.out.println( map.put("Banana", 3) );
	  System.out.println( map.put("Lemon", 4) );
	  
	  System.out.println(map);
	  
	  System.out.println(map.get("Apple"));
	  System.out.println(map.remove("Lemon"));
	  System.out.println(map);
  }
}
