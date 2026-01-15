package JavaPackage;

abstract class Vehicle6 {
	public abstract void start();

	public abstract void run();

	public abstract void stop();
}


public class LocalInner {

	public static void main(String[] args) {
		
		class WagonR extends Vehicle6 {

			@Override
			public void start() {
				System.out.println("WagonR.start()");
				System.out.println();
			}

			@Override
			public void run() {
				System.out.println("WagonR.run()");
				System.out.println();
			}

			@Override
			public void stop() {
				System.out.println("WagonR.stop()");
				System.out.println();
			}

		}

		WagonR vxi = new WagonR();
		vxi.start();
		vxi.stop();
		vxi.run();
	}

}