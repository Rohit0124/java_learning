//package JavaPackage;
//
//public class power 
//{
//public static void main(String[]args)
//{
//	int n=3,p=4, a=1;
//	
//	for(int i=1; i<=p; i++)
//	{
//		a=a*n;
//	}
//	System.out.print(a);
//}  
//}

package JavaPackage;
import java.util.*;
public class power 
{
public static void main(String[]args)
{
int n, p, a=1;
System.out.print("Enter Number: ");
Scanner r=new Scanner(System.in);
n=r.nextInt();
System.out.print("Enter Power: ");
p=r.nextInt();

for(int i=1; i<=p; i++)
{
	a=a*n;
}
System.out.print("Result is: "+a);
}
}