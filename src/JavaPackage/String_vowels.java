package JavaPackage;
/*
public class String_vowels 
{
	public static void main(String[] args) 
	{
	String s = "Happy Diwali ";
	int count=0;
	for(int i=0; i<s.length(); i++)
	{
		if(s.charAt(i)  == 'a' || s.charAt(i) == 'e' || s.charAt(i)  == 'i' ||  s.charAt(i)  == 'o' ||  s.charAt(i)  == 'u' )
	{
			count++;	
		}
		System.out.print(s.charAt(i));
	}
	System.out.println("\ntotal vowels: "+count);
}
}
*/

public class String_vowels
{
public static void main(String[]args)
{
	String s = "Happy Diwali Guys"
			+ " ";
	int count = 0;
	for(char c :s.toCharArray())
	{
	   if(Character.isUpperCase(c))
	   {
		 count++;
	   }
	}
	System.out.println(count);
	
}
}

/*
// conver into uppercase 

public class String_vowels 
{
	public static void main(String[] args) 
	{
	String s = "Happy Diwali ";
	String c = s.toUpperCase();
	System.out.print(c);
	}
}
*/

// Conver into LowerCase
/*
public class String_vowels 
{
	public static void main(String[] args) 
	{
	String s = "Happy Diwali ";
	String c = s.toLowerCase();
	System.out.print(c);
	}
}*/
