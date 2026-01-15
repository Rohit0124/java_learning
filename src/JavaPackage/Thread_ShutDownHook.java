package JavaPackage;

class MyThread2 extends Thread {
	public void run() {
		for (int i = 0; i < 5; i++) {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			System.out.println("shut down hook task completed.." + i);
		}
	}
}

public class Thread_ShutDownHook {
	public static void main(String[] args) throws Exception {
		Runtime r = Runtime.getRuntime();
		r.addShutdownHook(new MyThread2());
		System.out.println("Now main sleeping... press ctrl+c to exit");
		try {
			Thread.sleep(9000);
		} catch (Exception e) {
		}
	}
}
