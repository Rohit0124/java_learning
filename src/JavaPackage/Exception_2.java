package JavaPackage;

import java.util.Scanner;
public class Exception_2 
{
public static void main(String[] args)
{
	Scanner r = new Scanner(System.in);
//	r.next();
	String s = "hii";
	
	try
	{
		System.out.println("Hello.......1");
		System.out.println("Hello.......1");
		System.out.println("Hello.......1");
		System.out.println("Hello.......1");
		System.out.println(s.charAt(19));
		System.out.println("Length of s is: "+s.length());
		System.out.println(100/10);
	}
	
	catch (NullPointerException e)
	{
		System.err.println(e.toString());
	}
	
	catch (ArithmeticException e)
	{
		e.printStackTrace();	
		System.err.println("Arithmetic Excepion aaya");
	}
	
	catch(Exception e)
	{
//		e.printStackTrace();
		System.err.println("Excepion aaya");
	}
	
	finally
	{
		r.close();
		System.out.println("Resources closed");
	}
	
	
	System.out.println("Hello.......5");
	System.out.println("Hello.......6");
	System.out.println("Hello.......7");
	System.out.println("Program successfully terminated");
}
}
