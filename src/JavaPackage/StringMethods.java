package JavaPackage;

public class StringMethods
{
public static void main(String[]args)
{
	
	String s = "Hello Guys Happy DIWALI ";
	String s2 = "Hello Guys HAPPY DIWALI";
	int n = 102;
	System.out.println(s);
	System.out.println("Point index: "+s.charAt(8));           // Point Word
	System.out.println("Total length: "+s.length());            // total length of String
	System.out.println("Space remove: "+s.trim());              // first & last space removed
	System.out.println("camparing string: "+s.equals(s2));          // camparing String equal or not
	System.out.println("igonred case: "+s.equalsIgnoreCase(s2));// ignored Case(upper or lower)
	System.out.println("Check Equal: "+s == s2);               // check equal or not
	System.out.println("start string by: "+s.substring(3));        // start by index substitude string, start string by index
	System.out.println("start string to where to: "+s.substring(6,10));     // starts kahan se kahan tak
	System.out.println("Convert in Upercase: "+s.toUpperCase());       // convert whole string into Capital Latters
	System.out.println("Convert in Lowercase: "+s.toLowerCase());       // convert whole string into small Latters
	System.out.println("Joint String: "+s.concat(s2));          // Joint both Strings
	System.out.println("word exite or not: "+s.contains("Hello"));   // check word exit or not
	System.out.println("ckeck word start by: "+s.startsWith("Hello"));  // check string start with
	System.out.println("check space: "+s.endsWith(" "));        // check string end with space or not
	System.out.println("Joint value in string: "+String.format("Hello %d how are you", n));  //joint n value in string at %d
	
	String[] sp = s2.split(" ");                //Split whole String in Words
	for(String st: sp)
	{
		System.out.println(st);
	} 
	
}
}
