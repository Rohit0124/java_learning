package JavaPackage;
import java.util.Scanner;
public class switch_weeks_example 
{
public static void main(String[]args)
{
int n;
System.out.println("Enter a num");
Scanner sc=new Scanner(System.in);
n=sc.nextInt();
switch(n)
{
case 1:
System.out.println("Monday");
break;
case 2:
System.out.println("Tuesday");
break;
case 3:
System.out.println("Wednesday");
break;
case 4:
System.out.println("Thusday");
break;
case 5:
System.out.println("Friday");
break;
case 6:
System.out.println("Saterday");
break;
case 7:
System.out.println("Sunday");
break;
default:
System.out.println("Invalid");
}
}
}
