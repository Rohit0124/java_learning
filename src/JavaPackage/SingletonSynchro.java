package JavaPackage;

public class SingletonSynchro extends Thread {

	  public void run() {
		for (int i = 0; i < 5; i++) {
			Singleton obj = Singleton.getInstance();
			System.out.println(obj + "  " );
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) {
		SingletonSynchro t1 = new SingletonSynchro();
		SingletonSynchro t2 = new SingletonSynchro();
		SingletonSynchro t3 = new SingletonSynchro();
		SingletonSynchro t4 = new SingletonSynchro();
		SingletonSynchro t5 = new SingletonSynchro();
		SingletonSynchro t6 = new SingletonSynchro();

		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
		t6.start();

	}
}