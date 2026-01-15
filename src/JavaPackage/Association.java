package JavaPackage;

class Carr1
{
	private String name;
	private String color;
	 Engine e;
	public Carr1(String name,String color)
	{
		e = new Engine();
		this.name=name;
		this.color=color;
		System.out.println("Carr.Carr()");
	}
	public void print()
	{
		System.out.println(name);
		System.out.println(color);
		System.out.println(e.hp);
		System.out.println(e.torqe);
	}
}


class Engine
{
	int hp;
	int torqe;
}



public class Association {

	public static void main(String[] args) {
		Carr1 Tesla = new Carr1("V10","Black");
		Tesla.e.hp=330;
		Tesla.e.torqe=120;
		Tesla.print();
	}

}
