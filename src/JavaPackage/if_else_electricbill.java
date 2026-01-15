//package JavaPackage;
//import java.util.Scanner;
//public class if_else_electricbill 
//{
//public static void main(String[]args)
//{
//int n;
//System.out.println("Enter The Number");
//Scanner r= new Scanner(System.in);
//n=r.nextInt();
//
//if(n>=1 && n<100)
//{
//System.out.println("your bill is:"+n*2);
//}
//
//else if(n>=101 && n<=200)
//{
//System.out.println(100*2+(n-100)*5);	
//}
//else if(n>=201 && n<=300)
//{
//System.out.println(100*2+200*5+(n-200)*7);	
//}
//else if(n>=301 && n<=400)
//{
//System.out.println(100*2+200*5+300*7+(n-300)*10);	
//}
//else if(n>=301 && n<=400)
//{
//System.out.println(100*2+200*5+300*7+400*10+(n-400)*15);	
//}
//else
//{
//System.out.println("invalid");	
//}
//}
//}
//For Practice:-
package JavaPackage;
import java.util.Scanner;
public class if_else_electricbill
{
public static void main(String[]args)
{
int n;
System.out.println("Enter Any Number");
Scanner r=new Scanner(System.in);
n=r.nextInt();

if(n>=1 && n<=100)
{
	System.out.println("your bill is:"+n*2);
}
else if(n>=101 && n<=200)
{
System.out.println("your bill is: "+(100*2+(n-100)*5));	
}
else if(n>=201 && n<=300)
{
System.out.println("your bill is: "+(100*2+200*5+(n-200)*7));
}
else if(n>=301 && n<=400)
{
System.out.println("your bill is: "+(100*2+200*5+300+7+(n-300)*10));
}
else if(n>=401 && n<=500)
{
System.out.print("your bill is: "+(100*2+200*5+300*7+400*10+(n-400)*15));	
}
else
{
	System.out.println("invalid");
}
}
}

