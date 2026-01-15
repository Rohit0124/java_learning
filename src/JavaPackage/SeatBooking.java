package JavaPackage;

//Example of Multithreading.
//
class Domain
{
	int total_seats = 100;
	
	// synchronized void SeatBooking(int req)            //use synchronized to fixed.
  public void SeatBooking(int req)
{
if (req <= total_seats)
{
	System.out.println(req + " Booking successful...");
	total_seats = total_seats - req;
	System.out.println(" Now we have only : "+ total_seats);
}
else
{
	System.out.println(req+ " HouseFull we have only" + total_seats);
}
}
}
public class SeatBooking extends Thread
{
	static Domain ob;
	int req;
	
	public void run()
	{
		ob.SeatBooking(req);
	}
	public static void main(String[] args)
	{
		ob = new Domain();
		SeatBooking t1 = new SeatBooking();
		SeatBooking t2 = new SeatBooking();
		SeatBooking t3 = new SeatBooking();
		t1.req = 90;
		t1.start();
		t2.req = 50;
		t2.start();
		t3.req = 10;
		t3.start();
		
	}
}
