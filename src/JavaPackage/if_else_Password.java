package JavaPackage;
import java.util.Scanner;
public class if_else_Password 
{
public static void main(String[]args)
{
	int Password;
	System.out.println("Enter the Paaword: ");
	Scanner r=new Scanner(System.in);
	Password=r.nextInt();
	
	if(Password==5588)
	{
		System.out.println("Correct:");
		System.out.println("My Name:= Rohit kumar");
		System.out.println("My Age:= 21");
		System.out.println("My Contact: 9953974982");
		System.out.println("My Address: Noida");
	}
	else
		System.out.print("Incorrect");
}
}
