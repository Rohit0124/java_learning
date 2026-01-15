package JavaPackage;

import java.util.LinkedHashMap;

public class CollLinkedMap 
{
    public static void main(String[] args)
    {
    	LinkedHashMap <String,Integer> map = new LinkedHashMap<>();
    	
    	map.put("Indrajit", 1);
    	map.put("Hani", 2);
    	map.put("Kamal", 3);
    	map.put("Karan", 4);
    	System.out.println(map);
    	
    	System.out.println(map.remove("Hani"));
    	System.out.println(map.containsValue(2));
    	System.out.println(map.get("Kamal"));
    	System.out.println(map.reversed());
    	System.out.println(map.values());
    	System.out.println(map.putFirst("Karan", 1));
    	System.out.println(map);
    }
}
