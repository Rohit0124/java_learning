package JavaPackage;

import java.util.Scanner;

public class ExceptionHandling 
{
public static void main(String arg)
{
	Scanner sc = new Scanner(System.in);
	int sum = 0, n=10;
	int arr[] = {1,2,3,4,5,6,7};
	
	for(int i = 0; i<=arr.length; i++)
	{
		sum = sum + arr[i];
		System.out.print(arr[i]+ " ");
	}
	System.out.println();
	System.out.println(sum);
}
}
