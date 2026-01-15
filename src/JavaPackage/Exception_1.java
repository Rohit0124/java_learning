package JavaPackage;

public class Exception_1 
{
	public static void main(String[] args)
	{
		String s = "Hii";
		
		try
		{
			System.out.println("Hello.......1");
			System.out.println("Hello.......1");
			System.out.println("Hello.......1");
			System.out.println("Hello.......1");
			System.out.println("Length of s is: "+s.length());
		}
		
		catch (NullPointerException e)
		{
			System.err.println("Exception aaya");
		}
		
		System.out.println("Hello.......5");
		System.out.println("Hello.......6");
		System.out.println("Hello.......7");
		System.out.println("Program successfully terminated");
    }
}
