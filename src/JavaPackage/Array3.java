package JavaPackage;

public class Array3 
{
		public static void printArr(int arr[]) 
		{
			for (int row = 0; row < arr.length; row++)
			{
				System.out.print(arr[row] + "  ");
			}
		}

		public static void main(String[] args) 
		{

//			int arr[] = new int[]{ 1, 2, 32, 4, 2, 553, 332 };
			 
			printArr(new int[]{ 1, 2, 32, 4,6,4,55, 2, 553, 332 });
		}

}



//public class Array3 
//{
//	public static void printArr(int n,int... a) 
//	{
//		for (int row = 0; row <= a.length; row++) 
//		{
//			System.out.print(a[row] + "  ");
//		}
//	}
//
//	public static void main(String[] args) {
//		printArr(2, 3, 4, 5, 6, 7, 8, 9, 87, 54, 3, 22, 1, 1, 1, 3, 5);
//	}
//
//}



//public class Array3
//{
//	public static void printArr(int a[]) 
//   {
//		for(int n : a)
//		{
//			System.out.print(n+" ");
//		}
//	}

//	public static void main(String[] args) {
//		printArr(new int[] { 87, 54, 3, 22, 1, 1, 1, 3, 5 });
//	}
//}