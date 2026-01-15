package JavaPackage;

class cons
{
	String name;
	int a;
	
//	cons()
//	{
////		name = "Rohit";
////		a = 12;
////		System.out.println(name+" "+a);
//	}
	void show()
	{
		System.out.println(name+" "+a);
	}
	cons(String names, int b)
	{
		name = names;
		a = b;
		System.out.println(name+"... "+a);
	}
	
}
public class Construct 
{
    public static void main(String[] args)
    {
//    	cons r = new cons();
//    	r.show();;
    	cons c = new cons("Amit ",10);
    }
}
