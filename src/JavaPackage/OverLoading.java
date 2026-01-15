package JavaPackage;

public class OverLoading
{

	String name, gender, color;

	public OverLoading() {
		System.out.println("OverLoading.OverLoading()");
	}

	public OverLoading(String name, String gender, String color) {
		this(gender, color);
		this.name = name;
		System.out.println("OverLoading.OverLoading(3)");
	}

	public OverLoading(String gender, String color) {
		this(color);
		this.gender = gender;
		System.out.println("OverLoading.OverLoading(2)");
	}

	public OverLoading(String color) {
		this();
		this.color = color;
		System.out.println("OverLoading.OverLoading(1)");
	}

	public void show() {
		System.out.println("Name is: " + name);
		System.out.println("Gender is: " + gender);
		System.out.println("Color is: " + color);
	}

	public void sum() {
		System.out.println(100);
	}

	public void sum(int n) {
		System.out.println(100 + n);
	}

	public void sum(int a, int b) {
		System.out.println(100 + a + b);
	}

	public void sum(int a, float b) {
		System.out.println(100 + a + b);
	}

	public void sum(float a, int b) {
		System.out.println(100 + a + b);
	}

	public void sum(float a, float b) {
		System.out.println(100 + a + b);
	}

	public static void main(String[] args) 
	{
		OverLoading o = new OverLoading("Guest","male","Brown");
//		o.sum();
//		o.sum(10);
//		o.sum(10, 20);
//		o.sum(10, 33.3f);
//		o.sum(1.01f, 33);
//		o.sum(10);
		o.show();
	}
}
