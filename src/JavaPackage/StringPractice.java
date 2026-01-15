package JavaPackage;

import java.util.ArrayList;
import java.util.HashMap;

public class StringPractice
{
public static void main(String[] args)
{
//	ArrayList<Integer> listSpace,listIndexA;
	ArrayList<Integer> listSpace = new ArrayList<Integer>();
	ArrayList<Integer> list = new ArrayList<Integer>();
	int count=0, count1=0; 
	String a = "Rohit Kumar Mathur:-";
	System.out.println(a);
	
	a = a.toLowerCase();
	HashMap<String, ArrayList<Integer>> hashmap = new HashMap<String, ArrayList<Integer>>();
	
	for(int i=0; i<a.length(); i++)
	{
		char ch = a.charAt(i);     // R start
		
		// count space
		if(ch == ' ')
		{
			count++;
			listSpace.add(i);
		}
		
		// point to index of a.
		if(ch == 'a') 
		{
			count1++;
			list.add(i);
		}
		
//		
//		if (hashmap.containsKey(String.valueOf(ch))) 
//		{
//			ArrayList<Integer> indexes = hashmap.get(String.valueOf(ch));
//			indexes.add(i);
//			
//			hashmap.put(String.valueOf(ch), indexes);
//		} else 
//		{
//			ArrayList<Integer> indexes = new ArrayList<>();
//			indexes.add(i);
//			
//			hashmap.put(String.valueOf(ch), indexes);
//		}
//		
//	}
//	System.out.println(hashmap);

	System.out.println("Count Space: "+count);        // count space.
	System.out.println("Count Repeat(a): "+count1);   // count repeate a alpha.
	System.out.println("Count Index(a): "+list);  
	System.out.println("Count Index(Space): "+listSpace);  // Point Index.
//	System.out.println("Convert in Capital: "+a.replace(,0));
	


	System.out.println("Convert in Capital: "+a.toUpperCase());       // change to Capital.
	System.out.println("index of alpha: "+a.indexOf('a'));            // point to indix of a.
	System.out.println("Total length of string: "+a.length());        // total Alpha in string.
	System.out.println("index of Alpha: "+a.charAt(6));               // point to word.
	System.out.println(a.contains("Rohit"));              //check word exit or not
	
	
	
	
}
	
		
//		 Count Duplicate Characters
			
//			char[] ch = a.toCharArray();
//			for(int i=0; i<ch.length; i++)
//			{
//				// Count Alphabets
//				for(int j=i+1; j<ch.length; j++)
//				{
//					// Total duplicate alpha in String.
//					if(ch[i] == ch[j])
//					{
//						System.out.println(ch[j]);
//						count++;
//					}
//					
//				}
		//
//			}
//			System.out.println("Total Repeated alpha: "+count);
			

	// both String are Equal or not.
//	String b = new String("Rohit Kumar Mathur");
//	
//	if(a == b)
//	{
//		System.out.println("Equal");
//	}
//	else
//	{
//		System.out.println("Not Equal");
//	}
	
//	if(a.equals(b))
//	{
//		System.out.print("Equal");
//	}
//	else
//	{
//		System.out.print(("Not Equal"));
//	}
	
}
}
