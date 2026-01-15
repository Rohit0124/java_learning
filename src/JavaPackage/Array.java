package JavaPackage;


import java.util.Scanner;
public class Array
{
public static void main(String[] args) 
{
	Scanner sc = new Scanner(System.in);
	int sum = 0, n = 10;
//	int a[] = {1,2,3,4,5,6,7};
//	System.out.println(a[5]);
	int a[] = new int[5];
	for(int i = 0;i < a.length; i++)
	{
		System.out.print("Enter number: ");
		a[i] = sc.nextInt();
	}
	for(int i = 0;i < a.length; i++)
	{
		sum = sum + a[i];
		System.out.print(a[i] + " ");
	}
	System.out.println();
	System.out.println(sum);
}
}


 /*
// Static Array Example
public class Array
{
    public static void main(String[] args) 
    {
	   int a[] = new int[5];
       a[0] = 10;
       a[1] = 20;
       a[2] = 30;
       a[3] = 40;
       a[4] = 50;
       
       for(int i=0; i<5; i++)
       {
          System.out.println(a[i]);
       }
    }
}
*/


//public class Array
//{
//    public static void main(String[] args) 
//    {
//       int a[] = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,17};
//     //System.out.println("index of : "+a[16] + "Index: "+ a.);
//       for(int i=0; i<=a.length; i++)
//    {
//	    if (a[i] == 17) {
//		System.out.println("Index of 17 is: "+ i);
//		break;     // terminate loop when it find 17 first time, then not find second 17.
//	}
//}
//}
//}
