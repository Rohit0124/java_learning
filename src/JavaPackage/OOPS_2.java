package JavaPackage;

class DucatStudent {
	int i = 90;
	String name;
	int id;
	static String instituteName;

	public void print() {
		System.out.println("Name is: " + name);
		System.out.println("Id is: " + id);
		System.out.println("InstituteName is: " + instituteName);
		System.out.println();
	}
}

class Test1 extends DucatStudent {
	int i = 70;
	public void m1() {
		int i = 89;
		System.out.println(i);
		System.out.println(this.i);
		System.out.println(super.i);
	}
}

public class OOPS_2 {

	public static void main(String[] args) {
		DucatStudent d = new DucatStudent();
		d.name = "Hello";
		d.print();
		System.out.println(d.toString());

		OOPS_2 o = new OOPS_2();
		o.toString();
		Test1 t = new Test1();
		t.m1();
	}

}