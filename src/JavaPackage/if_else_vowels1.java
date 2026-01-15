package JavaPackage;

import java.util.Scanner;
public class if_else_vowels1 
{
public static void main(String[]args)
{
char ch;
System.out.print("Enter any Character");
Scanner r = new Scanner(System.in);
ch=r.next().charAt(0);
if(ch=='a' ||  ch=='i' ||  ch=='o'  ||  ch=='u'  ||  ch=='e')
{
System.out.print("vowel");	
}
else
{
	System.out.print("Invalid");
}
}

}
