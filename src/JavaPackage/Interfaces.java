package JavaPackage;

interface Vehiclee 
{
   public static final String VEHICLE_NAME= "Vehicle";
   abstract void start();
   abstract void run();
   public abstract void stop();
}


interface Carr
{
	public void device();
}


class Fortuner implements Carr,Vehiclee
{   
	@Override
	public void start()
	{
    System.out.println("Fortuner.start()");	
	}
	
	@Override
	public void run()
	{
		 System.out.println("Fortuner.run()");	
	}
	
	@Override
	public void stop()
	{
		 System.out.println("Fortuner.stop()");	
	}
	
	@Override
	public void device()
	{
		 System.out.println("Fortuner.device(Google map...)");	
	}
}
	
	
public class Interfaces
{

public static void main(String[]args)	
{
	Fortuner r = new Fortuner();
	r.start();
	r.run();
	r.stop();
	r.device();
}
}

