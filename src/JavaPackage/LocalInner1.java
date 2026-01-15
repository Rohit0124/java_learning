package JavaPackage;

abstract class Vehicle7 {
	String name;
	public Vehicle7(String name)
	{
		this.name=name;
	}
	public abstract void start();

	public abstract void run();

	public abstract void stop();
}


public class LocalInner1 {

	public static void main(String[] args) {
		Vehicle7  v1 = new Vehicle7("Guest") {
			@Override
			public void start() {
				System.out.println(name+ " WagonR.start()");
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
		};
		
		
		
		v1.start();
		v1.run();
		v1.stop();
	}

}