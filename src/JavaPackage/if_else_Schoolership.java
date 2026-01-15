package JavaPackage;

import java.util.Scanner;

public class if_else_Schoolership {

	public static void main(String[] args) {
		
//		int marks = 85;
//		int income = 300000;
		int marks;
		int income;
		
		System.out.print("Enter the marks: ");
		Scanner r = new Scanner(System.in);
		marks = r.nextInt();
		
		System.out.print("Enter The income: ");
		income = r.nextInt();	

		// First Mehtod-
		if(marks >= 85)
		{
			if(income < 200000)
			{
				System.out.print("100% Schoolership");
			}
			else
			{
				System.out.print("50% Schoolership");
			}
		}
		else
		{
			System.out.print("Not Eligible for Schoolership");
		}

		
		// Second Methods		
//		if(marks >= 85 && income < 200000)
//		{
//			System.out.print("100% Schoolership");
//		}
//		else if(marks >=85 && income >= 200000)
//		{
//			System.out.print("50% Schoolership");
//		}
//		else
//		{
//			System.out.print("can't eligible for Schoolership");
//		}

	}

}
