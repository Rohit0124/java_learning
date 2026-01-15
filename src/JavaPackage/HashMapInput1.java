package JavaPackage;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Map.Entry;

public class HashMapInput1 
{
	
   public static void main(String[] args)
   {
	   int id=1;
	   HashMap<Integer, HashMap<String, String>> mainMap = new HashMap<>();
	   HashMap<Integer, HashMap<String, String>> tempMap = new HashMap<>();
	 
	    while(true) 
	    { 	
	    	System.out.print("Press 'A' to Add Record & 'S' to Save record.");
	    	Scanner sc = new Scanner(System.in);
	    	String choice = sc.nextLine();
	    	
	    	if (choice.equalsIgnoreCase(String.valueOf('A'))) 
	    	{	    		
	    		System.out.println("Enter Name: ");
	    		String name = sc.nextLine();
	    		
	    		System.out.println("Enter Address: ");
	    		String address = sc.nextLine();	
	    		
	    		HashMap<String, String> map1 = new HashMap<>();
				map1.put(name, address);
				tempMap.put(id, map1);
				id++;
	    	} 
	    	else if(choice.equalsIgnoreCase(String.valueOf('S'))) 
	    	{
	    		mainMap.putAll(tempMap);
	    		tempMap.clear();
				
	    		System.out.println(mainMap.toString());
	    	}
	    	
	    	System.out.println();
	    }
	    
   }
}
