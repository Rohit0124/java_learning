package JavaPackage;

class AutoMobile
{
	int model;
	boolean b=false;
	synchronized public void assemble(int model) throws InterruptedException
	{
		if(b)
		{
			wait();
		}
		this.model=model;
		System.out.println("Car Assembled : "+this.model);
		b=true;
		notify();
	}

	synchronized public void sale() throws InterruptedException
	{
		if(!b)
		{
			wait();
		}
		System.out.println("Sale : "+this.model);
		b=false;
		notify();
	}
}
