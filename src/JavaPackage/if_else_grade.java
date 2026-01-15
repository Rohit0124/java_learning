package JavaPackage;
import java.util.Scanner;
public class if_else_grade
{
public static void main(String[]args)
{
int n;
System.out.println("Enter Any Number");
Scanner r= new Scanner(System.in);
n=r.nextInt();

if(n>=90 && n<100)
{
	System.out.println("A+ Grade");
}
else if(n>=70 && n<89)
{
    System.out.println("B+ Grade");	
}else if(n>=60 && n<69) 
{
    System.out.println("First div");	
}
else if(n>=33 && n<59)
{
    System.out.println("Just Pass");	
}
else if(n>=0 && n<32)
{
    System.out.println("Fail");	
}
else
{
    System.out.println("Invalid");
}
}
}
