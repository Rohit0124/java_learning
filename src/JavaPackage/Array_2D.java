package JavaPackage;

public class Array_2D
{
/*	public static void main(String[]args)
	{
		
        int a[][] = {
        		      {1,2,3,4,5},
		              {5,4,3,2,1},
		              {2,4,6,8,10},
		            };
        System.out.print(a[2][3]);
}
}
*/




	public static void main(String[]args)
	{	
        int a[][] = {
        		      {1,2,3,4,5},
		              {5,4,3,2,1},
		              {2,4,6,8,0}
		            };
//        System.out.println(a.length);
        
        for(int row = 0; row < a.length; row++) 
        {
        	for(int col = 0; col < a[row].length; col++) 
        	{
        		System.out.print(a[row][col]+ " ");
        	}
        	 System.out.println();
        }
    }
}
