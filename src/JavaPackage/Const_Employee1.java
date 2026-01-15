package JavaPackage;

class constructor
{
	private String name;
	private int id;
	private String gender;
	
//Parameterized Constructor
	public constructor(String n, int i, String g)
	{
		name = n;
		id = i;
		gender = g;
		System.out.println("Para-Costructor called....");
	}
	
//	No-args Constructor
	public constructor()
	{
		name = "Guest";
		id = 122;
		gender = "male";
		System.out.println("No-args Costructor called....");
	}
	public void print()
	{
		System.out.println("Name is:" + name);
		System.out.println("Id is:" + id);
		System.out.println("Gender is:" + gender);
		System.out.println();
	}
	public String getName()
	{
		return name;
	}
	public int getId()
	{
		return id;
	}
	public String getGender()
	{
		return gender;
	}
	public void setName(String n)
	{
		name = n;
	}
	public void setId(int i)
	{
		id = i;
	}
	
	public void setGender(String g)
	{
		gender = g;
	}
}
	
public class Const_Employee1 
{
	

	public static void main(String[] args) 
	{
//		int n=99;
		constructor
		el = new constructor("vivek", 101, "male");
		el.print();
//		el.name ="Vivek";
		el.setName("Vivek");
		el.print();
		
		System.out.print(el.getName());
		System.out.print(el.getId());
		System.out.print(el.getGender());
		
		constructor e2 = new constructor("Amit", 102, "male");
		e2.print();
		e2.setId(202);
		e2.print();
		constructor e3 = new constructor("Keshav", 103, "male");
		e3.print();
	
		constructor e4 = new constructor("Shivam", 104, "male");
		e4.print();
		
		constructor e5 = new constructor();
		e5.print();


		System.out.print("Const_Employee1.main()");
		
	

}
}

