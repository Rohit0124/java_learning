package JavaPackage;
import java.util.*;
public class switch_Example 
{
public static void main(String[]args)
{
int num;
System.out.println("Enter Any Number");
Scanner r = new Scanner(System.in);
num= r.nextInt();

switch(num)
{
case 1: System.out.println("Rohit");
break;
case 2: System.out.println("Mohit");
break;
case 3: System.out.println("Amit");
break;
case 4: System.out.println("Gourab");
break;
default:System.out.print("Invalid");
}
}
}
