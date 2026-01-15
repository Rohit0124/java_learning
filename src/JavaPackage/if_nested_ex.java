package JavaPackage;

import java.util.Scanner;

public class if_nested_ex 
{
public static void main(String[]args)
{
	int a,b,c,d;
	System.out.println("Enter the Number");
	Scanner r=new Scanner(System.in);
	a=r.nextInt();
	b=r.nextInt();
	c=r.nextInt();
	d=r.nextInt();
	
	if(a>b && a>c && a>d)
	{
		System.out.println("A is greater");
	}
	else if(b>c && b>d)
	{
		System.out.println("B is greater");
	}
	else if(c>d)
	{
		System.out.println("C is greater");
	}
	else if(d>a)
	{
		System.out.println("D is greater");
	}
	else
	{
		System.out.println("All are Equal");
	}
}
}

