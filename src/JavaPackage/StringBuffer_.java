package JavaPackage;

public class StringBuffer_ 
{
public static void main(String[]args)
{
//  Immutable (can't change)
	String s = "Hello";
	s.concat("sir");
	System.out.println(s);
	
	
//  mutable (change)
	StringBuffer sb = new StringBuffer("Rohit");
	sb.append(" kumar");
	System.out.println(sb);
	
	sb.reverse();               //Reverse whole String
	System.out.println(sb);
}
}
