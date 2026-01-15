package JavaPackage;

class Database
{
	private Database()
	{
		System.out.println("Database.Database()");
	}
	static String compName = "HCL";
	//Early instantiation / Eager Loading
	static Database d2  = new Database();
	public static Database getInstance()
	{
		return d2;
	}
}

public class SigletonClass 
{
	public static void main(String[] args) 
	{
		Database d1 = Database.getInstance();
		Database d2 = Database.getInstance();
		Database d3 = Database.getInstance();
		Database d4 = Database.getInstance();
		Database d5 = Database.getInstance();
			
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);
		System.out.println(d4);
		System.out.println(d5);
		
	}

}

/*
package JavaPackage;

class Database
{
private Database()
{
	System.out.println("Database.Database()");
}

static Database d2 = null;
public static Database getInstance()
{
	//Lazy Loading
	if(d2==null)
	{
		d2 = new Database();
	}
	return d2;
}
}
public class SigletonClass 
{
	public static void main(String[] args) 
	{
		Database d1 = Database.getInstance();
		Database d2 = Database.getInstance();
		Database d3 = Database.getInstance();
		Database d4 = Database.getInstance();
		Database d5 = Database.getInstance();
			
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);
		System.out.println(d4);
		System.out.println(d5);
		
	}
}
*/





/*
NOTES:-
Singleton class-
 Ensure that only one instance of the exists.
#Forms of Singleton class pattern 
1Early Instantialion-the object creation takes place at the load time.
2Lazy Instantialion-the object creation is according to the requirement.
*/
 
