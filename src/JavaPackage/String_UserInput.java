package JavaPackage;

import java.util.Scanner;

public class String_UserInput 
{
public static void main(String[] args)
{
	
//	UserInput obj = new UseInput();
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter: ");
//	String n = sc.next();
//	char ch = n.charAt(0);
	
	char ch = sc.next().charAt(0);
	System.out.println(ch);
	
}
}
