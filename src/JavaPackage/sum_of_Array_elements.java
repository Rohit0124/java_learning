package JavaPackage;
import java.util.Scanner;
public class sum_of_Array_elements 
{
public static void main(String[]args)
{
	int a[]=new int[5]; int sum=0;
	System.out.println("Enter Array Elements:");
	Scanner r=new Scanner(System.in);
	
	for(int i=0;i<a.length;i++)
	{
		a[i]=r.nextInt();
	}
	System.out.print("Array Elements: ");
	
	for(int i=0;i<a.length;i++)
	    {
	    	sum=a[i]+sum;
	    	System.out.print(a[i]+" ");
	    }
    System.out.print("\nAddition of Array Elements: " +sum);
	    
}
}