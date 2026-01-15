package JavaPackage;

import java.util.Scanner;

public class if_else_maximum1 
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);	
int n1,n2;
System.out.println("enter a num:");
n1=sc.nextInt();

System.out.println();
n2=sc.nextInt();
if (n1 > n2)
{
System.out.println("n1 is max");
}
else if(n2 > n1)
{
	System.out.println("n2 is max");
}
else
{
	System.out.println("both are equal");
}
}
}
