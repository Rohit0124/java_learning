package JavaPackage;

//Overriding

class Shape                   // Polymorphirm.
{
	void draw()
	{
			
		System.out.println("Can't say Shape type");
	}
}
		
class PolySquare extends Shape
{
	void draw()
	{
		super.draw();
		System.out.println("Square Shape");
	}


public static void main(String[] args)
{
	PolySquare r = new PolySquare();
	r.draw();
				
}
}


