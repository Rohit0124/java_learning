package JavaPackage;

class Vehicle4
{
public void start() 
{
	System.out.println("Vehicle.start()");
	System.out.println();
}
public void run()
{
	System.out.print("Vehicle.run()");
	System.out.println();
}
public void stop()
{
	System.out.print("Vehicle.stop()");
	System.out.println();
}
}
class Car extends Vehicle4
{
	public void openRoof() 
{
		System.out.println("Car.openRoof()");
}
} 
public  class Vehicle
{
public static void main(String[] args)
{
	Car vl = new Car();
	vl.start();
	vl.run();
	vl.stop();
	vl.openRoof();
}
}