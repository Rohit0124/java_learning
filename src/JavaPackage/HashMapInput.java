package JavaPackage;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Map.Entry;

public class HashMapInput 
{
   public static void main(String[] args)
   {
	   HashMap<Integer, HashMap<String, String>> map = new HashMap<>();
	   HashMap<String, String> map1 = new HashMap<>();
//	   map1.put("Vivek", "Noida");
	   map.put(1, map1);
	  
	  
	    while(true) 
	    { 	
	    	Scanner sc = new Scanner(System.in);
	    	System.out.print("Press 'A' to Add & 'S' to Show: ");
	    	String choice = sc.nextLine();
	    	
	    	if (choice.equalsIgnoreCase(String.valueOf('A'))) 
	    	{
	    		System.out.print("Enter Name: ");
	    		String name = sc.nextLine();
	    		
	    		System.out.print("Enter Address: ");
	    		String address = sc.nextLine();		
	    		
	    	}
	    	
	    	else if(choice.equalsIgnoreCase(String.valueOf('S'))) 
	    	{
	    		 for (Entry<String, String> entry: map1.entrySet())
	    			 {
	    				 String s = entry.getKey();
	    				 String r = entry.getValue();
	    				// System.out.println(s+ ", " + r.toString());
	    				 System.out.println(map.toString());
	    			 }
	    		
	    		 break; 
	    	}
	
	    }
	
   }
}
