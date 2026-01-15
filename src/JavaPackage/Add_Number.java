package JavaPackage;
import java.util.Scanner;
public class Add_Number 
{
public static void main(String[]args)
{
	int a,b,c;
	System.out.println("Enter Two Number: ");
	Scanner r=new Scanner(System.in);
	a=r.nextInt();
	b=r.nextInt();
	c=a+b;
	System.out.print("Sum of Two Number: "+c);
}
}
 