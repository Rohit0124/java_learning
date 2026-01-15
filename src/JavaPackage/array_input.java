package JavaPackage;

import java.util.Scanner;
public class array_input 
{
public static void main(String[]args)
{
	
	int a[] = new int[5];
	Scanner r = new Scanner(System.in);
	
	for(int i=0; i<a.length; i++)
	{
		System.out.print("Enter for array["+ i + "]: ");
		a[i] = r.nextInt();
		System.out.print(a[i]+",");
	}
	
	for(int i=0; i<a.length; i++)
	{
//		System.out.print("["+ i + "]: ");
		System.out.print(a[i]+",");
	}
	System.out.println();

}
} 

