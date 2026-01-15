package JavaPackage;

public class if_nested_max
{
public static void main(String[]args)
{
int a=150, b= 180, c=120;	
if(a>b)
{
	if(a>c)
	{
		System.out.println("A is max");
	}
	else
	{
		System.out.println("C is max");
	}
}
else if(b>c) 
  {
   System.out.println("B is max");	
  }
else
  {
   System.out.println("Cis max");	
  }
}
}
