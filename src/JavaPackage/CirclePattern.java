package JavaPackage;

import java.util.Scanner;

public class CirclePattern 
{

	public static void main(String[] args) 
	{	   
		 int radius = 10;   
		 int centerX = radius, centerY = radius;     // center of the circle

		 for (int y = 0; y <= 2 * radius; y++) 
		 {
		    for (int x = 0; x <= 2 * radius; x++) 
		    {
		       // Calculate the distance from the center (x, y)
		       double distance = Math.sqrt(Math.pow(x - centerX, 2) + Math.pow(y - centerY, 2));

		       // If the distance is approximately equal to the radius, print a star
		       if (Math.abs(distance - radius) < 0.5) 
		       {
		          System.out.print("*");
		       } 
		       else
		       {
		          System.out.print(" ");
		       }
		    }
		    System.out.println();
		 }
		    
		
		   	
//		int dx, dy, radius, diameter, point;
//		System.out.println("Enter the radius: ");
//		Scanner sc = new Scanner(System.in);
//		radius = sc.nextInt();
//		
//		diameter = 2 * radius;
//		for(int i=0; i<=diameter; i++) 
//		{
//			for(int j=0; j<=diameter; j++)
//			{
//				 dx = j-radius;          //  |
//				 dy = i-radius;          //   __
//				 if(radius == (int)Math.sqrt(dx*dx+dy*dy))
//				 {
//					 System.out.print(" *");
//				 }
//				 else
//				 {
//					 System.out.print("  ");
//				 }
//			}
//			System.out.println();
//		}
//	 

		
		
//		int n=9;
//		
//		int i,j,k,a,b;
//		for(i=1; i<=n; i++)
//		{
//			switch(i)
//			{
//				case 1: case 9:
//					a=6;              // __
//					b=4;              // |
//					break;
//				case 2: case 8:
//					a=8;
//					b=2;
//					break;
//				case 3: case 7:
//					a=9;
//					b=1;
//					break;
////				case 4: case 6:
////					a=9;
////					b=1;
////					break;
////				case 5:
////					a=9;
////					b=1;
////					break;
//				default:
//					a=10;
//					b=0;
//			}
//			for(j=1; j<=b; j++)
//			{
//				System.out.print(" ");
//			}
//			for(k=1; k<=a; k++)
//			{
//				System.out.print("* ");
//			}
//			System.out.print("\n");
//		}
	}
}
