package JavaPackage;

abstract class Vehicle5 {

	private String name;

	public Vehicle5(String name) {
		this.name = name;
		System.out.println("Vehicle.Vehicle()");
	}

	public Vehicle5() {
		System.out.println("Vehicle.Vehicle()");
	}

	public abstract void start();

	public abstract void run();

	public abstract void stop();

}

class BMW1 extends Vehicle5 {

	public BMW1(String name) {
		super(name);
		System.out.println("Sedan.Sedan()");
	}

	@Override
	public void start() {
		System.out.println("BMW.start()");
	}

	@Override
	public void run() {
		System.out.println("BMW.run()");
	}

	@Override
	public void stop() {
		System.out.println("BMW.stop()");
	}


}

public class Inheritance2 {

	public static void main(String[] args) {
		
		Vehicle5 b1 = new BMW1("BMW A6");    //Upcasting
		b1.start();
		b1.run();
		b1.stop();

	}

}