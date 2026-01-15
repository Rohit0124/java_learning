package JavaPackage;

class MyThread1 implements Runnable
{
	public void run()
	{
		for(int i = 1; i<=5; i++)
		{
			System.out.print("Your thread name is: "+ Thread.currentThread());	
			try
			{
				Thread.sleep(2000);
			}
			catch (InterruptedException e) {e.printStackTrace();}
		}
	}
}

public class Thread_2 
{
   public static void main(String[] args)
   {
	   MyThread1 t1 = new MyThread1();
	   Thread th = new Thread();
	   th.start();
	   System.out.println();
   }
}

