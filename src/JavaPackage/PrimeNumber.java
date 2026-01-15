package JavaPackage;
import java.util.Scanner;

public class PrimeNumber 
{
   public static void main(String[] args)
   {
	   int n,count=0;
	   System.out.println("Enter a Number: ");
	   Scanner r = new Scanner(System.in);
	   n = r.nextInt();
	   
	   for(int i=1; i<=n; i++)
	   {
		   if(n%i==0)
		   {
			   count++;
		   }
	   }
	   if(count==2)
	   {
		   System.out.print("Prime Number");
	   }
	   else
	   {
		   System.out.print("Not Prime Number");
	   }
   }
}
