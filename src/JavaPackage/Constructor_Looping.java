package JavaPackage;
//import java.util.Scanner;
public class Constructor_Looping 
{
	public int power(int n, int p)
	{
		int power = n;
		for(int i=1; i<p; i++)
		{
			power = power*n;
		}
//	System.out.print(power);
		return power;
	}
public int minimum (int a,int b, int c)
{
if(a<b && a<c)
{
	return a;
}
else if(b<a && b<c)
{
	return b;
}
else
{
	return c;
}
}

public void isPrime(int myNum)
{
int s=0;
for( int i=2; i<=myNum/2;i++) 
{
	if(myNum % i==0)
	{
		s=1;
		break;
	}
}
if(s==0) 
{
System.out.println("Prime");
}
else {
	System.out.print("Not Prime");
}
}
public static void main(String[]args)
{
	Constructor_Looping obj= new Constructor_Looping();
	int n1=82, n2=101, n3=89;
	int min= obj.minimum(n1, n2, n3);
	 
	int p= obj.power(3,3);
    System.out.println("Power is: "+obj.power(2, 4));
    System.out.println("Power is: "+obj.power(2, 5));
    System.out.println("Power is: "+p);
    System.out.println("Min val is: "+min);
}
}
