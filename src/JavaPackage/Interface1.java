package JavaPackage;

interface Animal2
{
	void tiger();
	void dog();
}
public class Interface1 implements Animal2
{
//	 String tiger,dog; 

   
	public void tigerC() 
	{		
		System.out.println("TigerC is roar");
		System.out.println("TigerC have four legs");
	}
	
	@Override
	public void tiger() 
	{		
		System.out.println("Tiger is roar");
		System.out.println("Tiger have four legs");
	}
        
	@Override
	public void dog() 
	{		
		System.out.println("Dog is bark");
		System.out.println("Dog have four legs");
	}
   
	public static void main(String[] args)
	{
//		Animal2 r = new Interface1();        // it check abstract methods is exist in interface.
		Interface1 r = new Interface1();     // it access abstract & non abstract methods in class also interface.
		r.tiger();
		r.dog();
		r.tigerC();
	}

}
