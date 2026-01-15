 package JavaPackage;

import java.util.Scanner;
public class array_input_2D 
{
public static void main(String[]args)
{
	Scanner sc = new Scanner(System.in);
	int a[][] = new int[3][3];
			     
				for(int row = 0; row < a.length; row++)
				{
				for(int col = 0; col < a[row].length; col++)
				{
					System.out.print("Enter the number: a[" + row +"][" + col +"]: ");
					a[row][col] = sc.nextInt();
				}
				System.out.println();              //break line
				}
				
				
				for(int row = 0; row < a.length; row++)
				{
				for(int col = 0; col < a[row].length; col++)
				{
					System.out.print(a[row][col]+ " ");
				}
				System.out.println();              //break line
				}
}
}
