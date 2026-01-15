package JavaPackage;

public class array_multi
{
	public static void main(String[]args)
	{
		int multi = 1;
		int a[] = {1,2,3,4,5,6,7};
		for(int i=0; i<a.length; i++)
		{
			multi = multi * a[i];
			System.out.print(a[i] +" ");
		}
		System.out.println();             //break the line
		System.out.print("multi of array element : "+multi);
	}
	
}
