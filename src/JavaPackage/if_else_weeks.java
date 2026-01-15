package JavaPackage;
import java.util.Scanner;
public class if_else_weeks 
{
    public static void main(String[]args)
    {
	Scanner sc=new Scanner(System.in);
	int n;
	System.out.println("enter a num");
	n=sc.nextInt();
	if(n==1)
	{
		System.out.println("Monday");
	}
	else if(n==2)
	{
		System.out.println("Tuesday");
	}
	else if(n==3)
	{
		System.out.println("Wednesday");
	}
	else if(n==4)
	{
		System.out.println("Thusday");
	}
	else if(n==5)
	{
		System.out.println("Friday");
	}
	else if(n==6)
	{
		System.out.println("Saterday");
	}
	else if(n==7)
	{
		System.out.println("Sunday");
	}
	else
	{
		System.out.println("Invalid");
	}
  }
}
