package JavaPackage;

public class Star_Pattern
{

	public static void main(String[] args) 
	{
////		for(int row=4; row>=1; row--)
//		for(int row=1; row<=4; row++)
//		{
//			for(int i=1; i<=row; i++)
//			{
//				System.out.print("*");
//			}
//			System.out.println(" ");
//		}
//		
		
//		for(int i=1; i<=5; i++)
//		{
//			for(int j=1; j<=5; j++)
//			{
//				System.out.print("*");		
//			}
//			System.out.println( );
//		}
		
		
//		for(int i=1; i<=5; i++)
//			{
//				for(int j=1; j<=i; j++)
//				{
//					System.out.print(i+" ");		
//				}
//				System.out.println( );
//			}
		
		
//		for(int i=1; i<=5; i++)
//			{
//				for(int j=1; j<=i; j++)
//				{
//					System.out.print(j+" ");		
//				}
//				System.out.println( );
//			}
		
//		for(int i=1; i<=5; i++)
//		{
//			for(int j=1; j<=i; j++)
//			{
//				System.out.print(j+" ");		
//			}
//			System.out.println( );
//		}
		
		
//		for(int i=1; i<=4; i++)
//		{
//			for(int s=4; s>=i; s--)
//			{
//				System.out.print(" ");
//			}
//			for(int j=1; j<=i; j++)
//			{
//				System.out.print(" *");		
//			}
//			System.out.println( );
//		}
		 
//		for(int i=1; i<=4; i++)
//		{
//			for(int j=4; j>=1; j--)
//			{
//				if(j>i)
//				{
//				System.out.print(" ");
//			    }
//				else
//			    {
//				System.out.print(" *");		
//			    }
//		    } 
//			System.out.println( );
//	     }
		
		
//		for(int i=1; i<=4; i++)  //increase row ------
//		{
//			for(int j=1; j<=4; j++) // increase column |
//			{
//				if( i>=2 && j>=2 && i<=3 && j<=3 )
//				{
//				System.out.print("  "); //increase space ------
//			    }
//				else
//			    {
//				System.out.print(" *");		
//			    }
//		    } 
//			System.out.println();
//	    }
		
//		diagona pattern
//		for(int i=1; i<=4; i++)  //increase row ------
//		{
//			for(int j=1; j<=4; j++) // increase column |
//			{
//				if( i>=2 != j>=2 || i<=4 != j<=4 || i>=3 != j>=3 || i<=4 != j<=4 || i>=4 != j>=4 || i<=4 != j<=4)
//				{
//				System.out.print(" "); //increase space ------
//			    }
//				else
//			    {
//				System.out.print(" *");		
//			    }
//		    } 
//			System.out.println();
//	    }
		
		for(int i=1; i<=4; i++)  //increase row ------
		{
			for(int j=1; j<=4; j++) // increase column |
			{
				if( i>=4 != j>=4 || i<=1 != j<=1 || i>=3 != j>=3 || i<=4 != j<=4 || i>=4 != j>=4 || i<=4 != j<=4)
				{
				System.out.print(" "); //increase space ------
			    }
				else
			    {
				System.out.print(" *");		
			    }
		    } 
			System.out.println();
	     }
	}
}

