package JavaPackage;

class My_Thread extends Thread
{
	public void run()
	{
		for(int i = 1; i<=5; i++)
		{
			System.out.println("Your Thread Name is " + Thread.currentThread().getName()+"  "+i);
			
//			try
//				{
//					Thread.sleep(2000);
//				}
//				catch (InterruptedException e) {e.printStackTrace();
//			    }
			
			}
		}
	}


public class Thread_1 
{
public static void main(String[] args)
{
	My_Thread t1 = new My_Thread();
	t1.start();
	System.out.println("Hello......."); 
}
}

