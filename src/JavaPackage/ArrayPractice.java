package JavaPackage;

public class ArrayPractice 
{
	public static void main(String[] args)
	{
		int a[] = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};
//		System.out.println("index of : "+a[16] + "Index: "+ a);
		for(int i=0; i<a.length; i++)
		{
			System.out.println("Index is: "+ i);
			if (a[i] == 17) 
			{
				System.out.println("Index of 17 is : "+ i);
			}
		}

	
		
//		int a[] = {1,2,3,4,5,6,7};
//		int b[] = {2,4,6,8,10,12};
////		for(int i=0; i<=a.length; i++)
////		{
//			
////			System.out.print(a.length);
//		
//			System.out.println("Point to index: "+a[5]);
//			System.out.println("equals?: "+a.equals(b));
//			System.out.println("length of arrays: "+a.length);
//			System.out.println("Returns a string: "+a.toString());
//			System.out.println("Creates a copy of object: "+a.clone());
//			System.out.println("string empty ?: "+a.isBlank(b));
//			System.out.println("return hash code value of object: "+a.hashCode());
//			
////		}
	}
}

  