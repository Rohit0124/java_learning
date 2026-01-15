package JavaPackage;


class myThread extends Thread {
	public myThread(String name){
		super(name);
	}
	
	
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println("Your thread name is: " + Thread.currentThread().getName()+"  "+i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {e.printStackTrace();}
		}
	}
}

public class Thread1 {

	public static void main(String[] args) {
		myThread t1 = new myThread("MyThread-1");
		t1.start();
		System.out.println("Hello.............");

	}

}