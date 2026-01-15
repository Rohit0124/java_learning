package JavaPackage;

public class ThreadDaemon extends Thread
{
	@Override
	public void run()
	{
		System.out.println("Daemon running in main's background.....");
	}
	
public static void main(String[] args)
{
	ThreadDaemon r = new ThreadDaemon();
	r.setDaemon(true);
	r.start();
	
//	Thread.currentThread().setDaemon(true);      // it will throw an error
	System.out.println("main-method.....");        // msg dena compulsory h Daemon ko start krne ke liye
}
}



/*
daemon main method ke background  me run hoto h , it not visible us
Daemon method provide sevices to main thread  for background supporting task. ita a;so help to free the memory 
jab tak hum main method me koi msg n denge tab daemon method nhi chalega.
thread method me run method hota h , kisi bhi kaam ko krane ke liye hum run me hi code krde h
multi threading me hum output nhi bta sakte h, kyuki ki isme output change hota rhta h jvm to jvm.
garbagecollector unuse object ya data ko delete krta h
*/