package JavaPackage;

class Carr2
{
	private String name;
	private String color;
	static Engine1 e;
	public Carr2(String name,String color)
	{
		e = new Engine1();
		this.name=name;
		this.color=color;
		System.out.println("Carr.Carr()");
	}
	public void show()
	{
		System.out.println(name);
		System.out.println(color);
		System.out.println(e.hp);
		System.out.println(e.torqe);
	}
}


class Engine1
{
	int hp;
	int torqe;
	public void print()
	{
		System.out.println(hp);
		System.out.println(torqe);
	}
}



public class Association1 {

	public static void main(String[] args) {
		Carr2 Tesla = new Carr2("V10","Black");
		Tesla.e.hp=330;
		Tesla.e.torqe=120;
		System.out.println();
		Carr2.e.print();
	}

}