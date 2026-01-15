package JavaPackage;

import java.util.Scanner;

//public class Practice
//{
////	public static void main(String[] args)
//	{
//		int a,b;
//		System.out.println("Enter Number");
//		Scanner r = new Scanner(System.in);
//		a = r.nextInt();
//	    b = r.nextInt();
//      System.out.println(a+b);
//	    System.out.println(a*b);
//	}
	
	
//	public static void main(String[] args)
//	{
//		int n=5;
//		for(int i = 1; i<=10; i++)
//		{
//			System.out.println(i*n);
//		}
//	}
//		


//            Odd Even

//	public static void main(String[] args)
//	{
//		int n;
//		System.out.println("Enter a Number");
//		Scanner r = new Scanner(System.in);
//		n = r.nextInt();
//		
//		if(n%2==0)
//		{
//			System.out.print("Even");
//		}
//		else
//		{
//			System.out.print("Odd");
//		}
//	}
//	



//        Age for Vote

//	public static void main(String[]args)
//	{
//		int age;
//		System.out.println("Enter a numbber");
//		Scanner r = new Scanner(System.in);
//	    age = r.nextInt();
//	    
//		if(age>=18)
//		{
//			System.out.print("Vote");
//		}
//		else
//		{
//			System.out.print("NO Vote");
//		}
//	}

	
//	public static void main(String[] args)
//	{
//		int a,b;
//		char opr;
//		System.out.println("Enter number");
//		Scanner r = new Scanner(System.in);
//		a = r.nextInt();
//		
//		System.out.println("Enter an operator");
//		opr = r.next().charAt(0);
//		
//		System.out.println("Enter number");
//		b = r.nextInt();
//		
//		switch(opr)
//		{
//		case '+' : 
//			System.out.print(a+""+opr+""+b+"="+(a+b));
//			break;
//		case '-' : 
//			System.out.print(a-b);
//			break;
//		case '*' : 
//			System.out.print(a*b);
//			break;
//		}
//	}
//}


//class thred extends Thread
//{
//	public void run()
//	{
//		for(int i=0; i<=10; i++)
//		{
//			System.out.println("Rohit");
//		}
//	}
//}
//public class Practice
//{
//public static void main(String [] args)
//{
//	thred r = new thred();
//	r.start();
//}
//}

// Example of Constructor
//class Practice
//{
//	int a; String name;
//	Practice()
//	{
//		a = 124; name = "Rohit";
//		System.out.println("constructor: "+a+" "+name);
//	}
//
//	public static void main(String[] args)
//	{
//		Practice r = new Practice();
//	}
//}


// super keyword
//public class Practice
//{
//	int a = 10;
//}
//class P extends Practice
//{
//	int a = 20;
//	System.out.println(a);
//	System.out.println(super.a);
//}
//class pr
//{
//public static void main(String[] args)
//{
//	P r = new P();
//}	
//}


//interface client
//{
//	void input();
//	void output();
//}
//class Practice implements client
//{
//
//	int rollno; String name;
//	// @Override
//	public void input() 
//	{
//	Scanner r = new Scanner(System.in);
//	System.out.print("Enter your Name: ");
//    name = r.nextLine();
//		
//    System.out.print("Enter your Roll no: ");
//    rollno = r .nextInt();  
//	}
//
//	// @Override
//	public void output() 
//	{	
//		System.out.print(name+" "+rollno);
//	}
//	
//	public static void main(String [] args)
//	{
////		Practice r = new Practice();      
//		client r = new Practice();
//		r.input();
//		r.output();
//	}
//}


// dout
// class Pr
//{
//	int a, b;
//	System.out.println("Enter");
//}
//class Practice extends Pr
//{
//	int a = 12, b = 24;
//	System.out.println(a+" "+b);
//
//	public static void main(String[] args)
//	{
//		Practice r = new Practice(); 
//	}
//}
 

// class Pr
//{
//	int marks;
//	String name;
//	void input()
//	{
//		System.out.print("Enter the Name & Marks: ");	
//	}
//	
//}
//class Practice extends Pr
//{
//	void show()
//	{
//		marks = 234; name = "Rohit"; 
//		System.out.println(name+" "+marks);
//	}
//
//public static void main(String[] args)
//{
//	Practice r = new Practice(); 
//	r.input();
//	r.show();
//}
//}


//interface Rohit
//{
//	void input();
//	void output();
//}
//class Practice implements Rohit
//{
//	String name; int rollno;
//	
//	@Override
//	public void input() 
//	{
//		Scanner r = new Scanner(System.in);
//		System.out.print("Enter Your Name: ");
//		name = r.nextLine();
//		
//		System.out.print("Enter Your Rollno: ");
//		rollno = r.nextInt();	
//	}
//	   h     
//	@Override
//	public void output() 
//	{
//		System.out.print(name+" "+rollno);
//		
//	}
//	
//	public static void main(String[] args)
//	{
//		Rohit r = new Practice();
//		r.input();
//		r.output();
//	}
//}

//class Practice
//{
//	public static void main(String[] args)
//	{
//	int n;
//	System.out.println("Enter Number: ");
//	Scanner r = new Scanner(System.in);
//	n= r.nextInt();
//	
//	switch(n)
//	{
//	case 1: System.out.println("Monday");
//	break;
//	
//	case 2: System.out .println("tuesday");
//	break;
//	
//	case 3: System.out.println("Wednesday");
//	break;
//	
//	case 4: System.out.println("Thusday");
//	break;
//	
//	case 5: System.out.println("Friday");
//	break;
//	
//	case 6: System.out.println("saterday");
//	break;
//	
//	case 7: System.out.println("sunday");
//	break;
//	
//	default: System.out.println("Invalid");
//	}
//	}
//}

//
//class Practice
//{
//	public static void main(String[]args)
//	{
//		int n, f;
//		Scanner r = new Scanner(System.in);
//		
//		System.out.println("Enter Number");
//		n = r.nextInt();
//		f = r.nextInt();
//		
//		for(int i=0; i<=0; i++)
//		{
//			n++;
//			if(n%i==0)
//			{
//				f++;
//			}
//		}
//		if(n==2)
//		{
//			System.out.print("Even");
//		}
//		else
//		{
//			System.out.print("Not Even");
//		}
//	}


// Use of this Keyword
//public class Practice
//{
//	int a;
//	Practice(int a)
//	{
//		
//		this.a=a;
//		System.out.print(a);
//	}	public static void main(String[] args)
//	{
//		Practice r = new Practice(100);
//	}	
//}


// Prim number
public class Practice
{
	public static void main(String[] args)
	{
		int n,f;
		System.out.print("Enter a number");
		Scanner r = new Scanner(System.in);
		n = r.nextInt();
		f = r.nextInt();
		
		for(int i=1; i<=n; i++)
		{
			if(n%i==0)
			{
				f++;
			}
		}
			if(f==3)
			{
				System.out.print("Prime");
			}
			else 
			{
			System.out.print("Not Prime");	
			}
		
	}
}




