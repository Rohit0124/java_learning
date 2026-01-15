package JavaPackage;

class StaticNested  
{
	String name;
	static String compName;
	
	static class Inner
	{
		int i = 90;
		static int ii = 90;
		
		public void show()
		{
			System.out.println(i);
//			System.out.print(name);
			System.out.print(compName);
		
		}
	}
}
 public class Outer
{
	public static void main(String[] args) 
	{
		StaticNested.Inner r = new StaticNested.Inner();
		r.show(); 

	}
}
 
 
 /*
   package JavaPackage;
  

 class StaticNested 
 {
 	String name;
 	static String compName;
 	
 	class Inner
 	{
 		int i = 90;
 		static int ii = 90;
 		
 		public void show()
 		{
 			System.out.println(i);
			System.out.println(name);
 			System.out.println(compName);
 		
 		}
 	}
 }
  public class Outer 
 {
 	public static void main(String[] args) 
 	{
 		StaticNested r = new StaticNested();
 		StaticNested.Inner sc = r.new Inner();
 		sc.show(); 

 	}
 }
*/
 
 
 
