package JavaPackage;

abstract class Vehicle3 {
	public abstract void start();

	public abstract void run();

	public abstract void stop();
}

public class Vehicle2 {
	public static void main(String[] args) {
		class WagonR extends Vehicle3 {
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
		vxi.run();
		vxi.stop();
	}
}