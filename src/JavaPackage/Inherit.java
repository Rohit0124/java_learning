package JavaPackage;

class Animal4
{
	String name;
	void m()
	{
		name = "Animals";
		System.out.println("Animal are different types");
	}
}
class Cat2 extends Animal4
{
	@Override
	void m()
	{
		name = "Cat2";
		System.out.println("Cat2 is a animal");
	}
}
class BabyCat2 extends Cat2
{
	@Override
	void m()
	{
		name = "BabyCat2";
		System.out.println("BabyCat2 is a animal");
	}
}
public class Inherit 
{
    public static void main(String[] args)
    {
    	BabyCat2 r = new BabyCat2();
    	r.m();
    }
}
