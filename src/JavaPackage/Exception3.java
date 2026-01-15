package JavaPackage;

import java.util.Scanner;
public class Exception3 
{
	public static void main(String[] args)
	{
		Scanner r = new Scanner(System.in);
		String s = "Hello guys";
		
		try
		{
			System.out.println("Hello.......1");
			System.out.println("Hello.......1");
			System.out.println("Hello.......1");
			System.out.println("Hello.......1");
			System.out.println(s.charAt(19));
			System.out.println("Length of s is: "+ s.length());
			System.out.println(100/10);
		}
		
		catch (Exception e)
		{
//			if(e instanceof NullPointerException)
//			{
//			System.err.print("NullPointerException");
//			}
//			else if(e instanceof ArithmeticException);
//			{
//				System.out.print("NullPointerException");
//			}
			System.err.println("Exception aaya");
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
