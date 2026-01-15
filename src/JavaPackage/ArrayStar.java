package JavaPackage;

import java.util.Scanner;

public class ArrayStar
{
  public static void main(String[] args) 
  {		    
	  int a;
	  System.out.println("Enter: ");
	  Scanner r = new Scanner(System.in);
	  a = r.nextInt();
	  
    for(int i=1; i<=a; i++)
    {
    	for(int j=1; j<=i; j++)
    	{
    		System.out.print("*");
    	}
    	
    	System.out.println();
    }
  }
}

 