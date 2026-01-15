package JavaPackage;

class Domain1 {
	int total_seats = 100;

	public void MultiSeatBooking(int req) {
		 
		 synchronized (this) {
			 if (req <= total_seats) {
					System.out.println(req + " Booking successful....");
					total_seats = total_seats - req;
					System.out.println("Now we have only : " + total_seats);
				} else {
					System.out.println(req + " HouseFull we have only " + total_seats);
				}
		}
	}
}

public class  MultiSeatBooking  extends Thread {

	static Domain1 ob;
	int req;

	@Override
	public void run() {
		ob.MultiSeatBooking(req);
	}

	public static void main(String[] args) {
		ob = new Domain1();
		MultiSeatBooking  t1 = new MultiSeatBooking ();
		MultiSeatBooking  t2 = new MultiSeatBooking ();
		MultiSeatBooking  t3 = new MultiSeatBooking ();
		t1.req = 90;
		t1.start();
		t2.req = 50;
		t2.start();
		t3.req = 10;
		t3.start();

	}
}
