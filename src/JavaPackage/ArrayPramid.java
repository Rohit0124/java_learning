package JavaPackage;

import java.util.Scanner;

public class ArrayPramid
{
  public static void main(String[] args) 
  {
	int n;
	System.out.println("Enter The Number: ");
	Scanner r = new Scanner(System.in);
	n=r.nextInt();
	
	for(int i=1; i<=n; i++)             // row
	{
//		for(int j=1; j<=n-i; j++)  
		for(int j=n; j>i; j--)          // space
		{
			System.out.print(" ");
		}
		for(int k=1; k<=i; k++)         // stars
		{
			System.out.print("* ");
		}
		System.out.println();		    // next line after each row
	}
	
  }
}
