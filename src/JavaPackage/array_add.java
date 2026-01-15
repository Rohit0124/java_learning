package JavaPackage;

public class array_add
{

public static void main(String[]args)
{
	int add = 0;
	int a[] = {1,2,3,4,5,6,7,8};
	for(int i=0; i<a.length; i++)
	{
		add = add + a[i];
		System.out.print(a[i] +" ");
	}
	System.out.println();             //break the line
	System.out.print("Add of array element : "+add);
}
}
