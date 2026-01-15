package JavaPackage;

class Wipro 
{
	private String name, gender;
	private int salary;

	public Wipro(String name, String gender, int salary) {
		this.name = name;
		this.gender = gender;
		this.salary = salary;
	}

	@Override
	public String toString() 
	{
		return "Wipro [name=" + name + ", gender=" + gender + ", salary=" + salary + "]";
	}

	

}

public class ObjectClassMethod 
{

	public static void main(String[] args) {
		Wipro ansh = new Wipro("Ansh", "M", 57899);
		System.out.println(ansh);
	}

}
