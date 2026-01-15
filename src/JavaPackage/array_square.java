package JavaPackage;

public class array_square 
{
public static void main(String[]args)
{
    int arr[] = {1,2,3,4,5,6,7,8};
	int square[] = new int[arr.length];

	for(int row = 0; row<arr.length; row++)
	{
		square[row] = arr[row] * arr[row];
		System.out.print(arr[row]+" ");	
	}
	System.out.println();
	for(int num : square)
	System.out.print(num+ " ");	
}
}
	
/*	//2d square
	int a[][] = { {1,2,3,4,5},{5,4,3,2,1} };
	int square[][] = new int[a.length][a[0].length];
	for(int i = 0; i<a.length; i++)
	{
		for(int j = 0; j<a[i].length; j++)
		{
			square[i][j] =  a[i][j] * a[i][j] ;
			System.out.print(a[i][j]+" ");
		}
		System.out.println();
	}
	    for(int[] row : square)
	    {
		for(int s : row)	
		System.out.print(s+ " ");
	    }
	
}
}
*/
