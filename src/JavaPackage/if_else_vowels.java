package JavaPackage;
import java.util.Scanner;
public class if_else_vowels 
{
public static void main(String[]args)
{
char ch;
System.out.print("Enter any Character");
Scanner r=new Scanner(System.in);
ch=r.next().charAt(0);
if(ch=='a')
{
System.out.println("vowel");	
}
else if(ch=='i')
{
	System.out.println("vowel");		
}
else if(ch=='o')
{
	System.out.println("vowel");		
}
else if(ch=='u')
{
	System.out.println("vowel");		
}
else if(ch=='e')
{
	System.out.println("vowel");		
}
else
{
System.out.print("invalid");	
}
}
}
