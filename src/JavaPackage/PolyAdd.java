package JavaPackage;

// OverLoading
public class PolyAdd       // Polymorphism.   
{
	void Add()
	{
		int a=2, b=4, c;
		c = a+b;
		System.out.println(c);
	}
	
	void Add(int x, int y)
	{
		int c;
		c = x+y;
		System.out.println(c);
	}
	
	double Add(int a, double b)
	{
		double c;
		c = a+b;
//		System.out.println(c);
		return c;
	}

public static void main(String[] args)
{
	PolyAdd r = new PolyAdd();
	r.Add();
	//r.Add(10.5,20.5);
	r.Add(12,24.5);
	System.out.println("added value is "+r.Add(10,11.50));
	
	
}
}



