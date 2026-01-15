 package JavaPackage;

public class Reverse 
{
public static void main(String[]args) 
{
int n=123,r;
for(int i=1; n>0; i++)
{
 r=n%10;
 n=n/10;
 System.out.print(r);
}
}
}

//package JavaPackage;
//
//public class Reverse
//{
//	public static void main(String[]args) 
//	{
//		int n=123,r;
//		
//		while(n>0)
//		{
//			r=n%10;
//			n=n/10;
//			System.out.print(r);
//		}
//
//	}
//}

//package JavaPackage;
//import java.util.Scanner;
//public class Reverse
//{
//	public static void main(String[]args) 
//	{
//		int n,r;
//		System.out.println("Enter a Number");
//		Scanner sc=new Scanner(System.in);
//		n=sc.nextInt();
//		
//		while(n>0)
//		{
//			r=n%10;
//			n=n/10;
//			System.out.print(r);
//		}
//
//	}
//}