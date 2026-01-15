package JavaPackage;

import java.util.Scanner;

public class Switch 
{
public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter a num : ");
	int n1 = sc.nextInt();
	
	System.out.println("Enter a num : ");
	int n2 = sc.nextInt();
	System.out.println("Enter any operator b/t(+,-,*,/,%)");
	char op = sc.next().charAt(0);
	
	switch (op)
	{
	case '+' : System.out.println();
	default:
		System.out.println("Invalid input");
	}
}
}
