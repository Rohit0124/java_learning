package JavaPackage;

public class Prime_Number
{
public static void main(String[]args)
{
int i, n=13,fact=0;
for(i=1; i<=n; i++)
{
	if(n%i==0)
	{
		fact++;
	}
}
	if(fact==2)
	{
		System.out.print("Prime");
	}
	else 
	{
	System.out.print("Not Prime");	
	}
	
	
//	Factor of the Number.......
//	int n=12;
//	for(int i=1; i<=n; i++)
//	{
//		if(n%i==0)
//		{
//			System.out.print(i+" , ");
//		}
//	}
	
}

}



