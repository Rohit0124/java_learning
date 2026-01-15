package JavaPackage;

class Animal 
{
   int a = 4;
   String str = "black";
}
class Dog1 extends Animal
{
	void show()
	{
		System.out.println("Legs & color of Dog: "+a+" "+str);
	}
}
public class Cat extends Animal
{
	void Display()
	{
		System.out.println("Legs & color of Cat: "+a+" "+str);
	}
	
	public static void main(String[] args)
	{
		Cat r = new Cat();
		r.Display();
		
		Dog1 d = new Dog1();
		d.show(); 
	}
}
