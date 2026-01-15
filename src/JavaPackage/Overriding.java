package JavaPackage;

class Animal1 {
	private String name;

	public Animal1(String name)
	{
		this.name=name;
	}
	public Animal1() {
	}

	public void eat() {
		System.out.println("Animal.eat()");
	}

	public void sleep() {
		System.out.println("Animal.sleep()");
	}
	
	public Vehicle sound() {
		System.out.println("Animal.sound()");
		return new Vehicle();
	}

	public void running() {
		System.out.println(name +" Animal.running()");
	}
}


class Dog extends Animal1
{

	public Dog(String string) 
	{
		super(string);
	}
	
//	@Override
//	public Verna sound()
//	{
//		System.out.println("Dog is barking..........");
//		return new Verna();
//	}
//	
//	public void play() {
//		System.out.println("Dog is playing..........");
//	}

}

public class Overriding {
	public static void main(String[] args) {
		Animal1 shimbha = new Dog("Shimbha");
		shimbha.eat();
		shimbha.sleep();
		shimbha.running();
		shimbha.sound();
//		shimbha.play();
		
	}

}