package JavaPackage;

public class if_else_maximum3 
{
public static void main(String[]args)
{
	int a=100,b=80,c=50;
	if(a>b && a>c)
	{
		System.out.println("A is max");
	}
	else if (b>a && b>c)
	{
		System.out.println("B is max");
	}
	else if(c>a && c>b)
	{
		System.out.println("C is max");
	}
	else
	{
		System.out.println("All are equal");
	}
}
}
