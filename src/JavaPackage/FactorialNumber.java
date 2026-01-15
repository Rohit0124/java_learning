package JavaPackage;
import java.util.Scanner;
public class FactorialNumber 
{
//   public static void main(String[] args)
//   {
//	   int n;
//	   System.out.print("Enter any number: ");
//	   Scanner r = new Scanner(System.in);
//	   n=r.nextInt();    // n=3
//	   FactorialNumber obj = new FactorialNumber();
//	   int result = obj.fact(n);    // fact=(3)
//	   System.out.println("Factorial of given number: "+result);
//   }
//   int fact(int n)   // n=3
//   {
//	   if(n==1)
//		   return 1;
//	   else
//		   return n*fact(n-1);    // 3*fact(2)
//   }
  
	public static void main(String[] args)
	   {
		   int n;
		   System.out.print("Enter any number: \n");
		   Scanner r = new Scanner(System.in);
		   n=r.nextInt();    // n=3

		   int result = 0;
		try {
			result = fact(n);
		} catch (Exception e) {

			e.printStackTrace();
		}    // fact=(3)
		   System.out.println("Factorial of given number: "+result);
	   }
	   static int fact(int n)         // n=3
	   {
		   if(n==1)
			   return 1;
		   else
			   return n*fact(n-1);     // 3*fact(2)
	   } 
}
