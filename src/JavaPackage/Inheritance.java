package JavaPackage;

//Multi-level
class Vehicle1 {

	private String name;

	public Vehicle1(String name) {
		this.name = name;
		System.out.println("Vehicle.Vehicle()");
	}

	public void start() {
		System.out.println(name + "  Vehicle.start()");
		System.out.println();
	}

	public void run() {
		System.out.println("Vehicle.run()");
		System.out.println();

	}

	public void stop() {
		System.out.println("Vehicle.stop()");
		System.out.println();

	}

}

//Child / Derived / sub-class 
class Car1 extends Vehicle1 {
	private String color;

	public Car1(String name, String color) {
		super(name);
		this.color = color;
		System.out.println("Car.Car()");
	}
	
	public String getColor()
	{
		return color;
	}

	public void openRoof() {
		System.out.println("Car.openRoof() "+color);
		System.out.println();

	}
}



class Verna extends Car1
{

	public Verna(String name, String color) {
		super(name, color);
		System.out.println("Sedan.Sedan()");
	}
	@Override
	public void start() {
		System.out.println("Verna starts with key");
		System.out.println();
	}

	public void closeRoof() {
		System.out.println("Car.closeRoof() "+getColor());
		System.out.println();

	}
	
}

class BMW extends Car1
{

	public BMW(String name, String color) {
		super(name, color);
		System.out.println("Sedan.Sedan()");
	}
	
	public void start() {
		System.out.println("we can this car with start button");
		System.out.println();
	}
	
	public void closeRoof() {
		System.out.println("Car.closeRoof() "+getColor());
		System.out.println();
	}
	
}

public class Inheritance {

	public static void main(String[] args) {
		Verna v1 = new Verna("Verna SX","Black");
		v1.start();
		v1.run();
		v1.stop();
		v1.openRoof();
		v1.closeRoof();
		
		
		BMW b1 = new BMW("BMW A6","Black");
		b1.start();
		b1.run();
		b1.stop();
		b1.openRoof();
		b1.closeRoof();

	}

}
