package JavaPackage;

import java.util.Scanner;

public class switch_calculator 
{
  public static void main(String[]args)
  {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter a num");
	int n1=sc.nextInt();
	
	System.out.println("Enter a num");
	int n2=sc.nextInt();
	
	System.out.println("Enter an operation b/w (+,-,*,/,%) : ");
	char op=sc.next().charAt(0);
	
	switch(op)
	{
	case '+':
	    System.out.print(n1+""+op+""+n2+"="+(n1+n2));
	    break;
	case '-':
		System.out.print(n1+""+op+""+n2+"="+(n1-n2));
		break;
	case '*':
		System.out.print(n1+""+op+""+n2+"="+(n1*n2));
		break;
	case '/':
		System.out.print(n1+""+op+""+n2+"="+(n1/n2));
		break;
	case '%':
		System.out.print(n1+""+op+""+n2+"="+(n1%n2));
		break;
	default :
		System.out.print("Invalid");
		
    }
  }
}
