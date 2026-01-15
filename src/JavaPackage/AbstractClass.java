package JavaPackage;

abstract class A
{
	abstract int add(int a, int b);
//	int multi(int a, int b)
//	{
//		return 0;
//	}
}	
 class B extends A
{
	 @Override
   	public int add(int a,int b)
   	{
		 int c;
		 c=a+b;
   		System.out.println("Add is: "+c);
		return 0;
   	}

}
public class AbstractClass
{
   public static void main(String[] args)
   {
	   B r = new B();
	   r.add(2,4);
   }
}


//abstract class Animal2
//{
//	abstract void sound();
//	void dance()
//	 {
//		System.out.println("none Abstract method");
//	 }
//}
//class Dog2 extends Animal2
//{
//	@Override
//	void sound() 
//	{	
//		System.out.println("Dog is Plyaing");
//	}
//	
////	public void sound()
////	{
////		System.out.println("Dog is Playing");
////	}
//}
//class Tiger extends Animal2
//{
//	public void sound()
//	{
//		System.out.println("Tiger is Running");
//	}
//}
//public class AbstractClass
//{
//	public static void main(String[] args)
//	{
//		Dog2 d = new Dog2();
//		Tiger t = new Tiger();
//		d.sound();
//		t.sound();
//		d.dance();
////		t.dance();
//	}
//}