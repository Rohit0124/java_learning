package JavaPackage;
import java.util.Scanner;
public class if_else_age 
{
public static void main(String[]args)
{
	int age;
	System.out.println("Enter Any Number:");
	Scanner r = new Scanner(System.in);
	age = r.nextInt();
	
	if(age > 18)
	{		
      System.out.println("Adult");
	}
	else
	{
		System.out.println("Not Adult");
	}
	
}
}
