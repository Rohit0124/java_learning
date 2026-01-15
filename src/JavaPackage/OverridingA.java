package JavaPackage;

class Demo  
{
	void draw()
	{
		System.out.println("Can't shape");
	}
}
class square extends Demo
{
	@Override
	void draw()
	{
		System.out.println("square shape");
	}
}
public class OverridingA
{
     public static void main(String[] args) 	
     {
    	 Demo  r = new Demo();
    	 r.draw();
	
     }
}

	
