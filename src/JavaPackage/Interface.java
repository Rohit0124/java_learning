package JavaPackage;
import java.util.*;

interface A3
{
	void input();
	void output();
}
class B2 implements A3
{
	String name;
	int rollno;
	
	@Override
	public void input()
	{
        Scanner r = new Scanner(System.in);
        System.out.print("Enter the Name: ");
        name = r.nextLine();
        
        System.out.print("Enter a Rollno: ");
        rollno = r.nextInt();
	}
	
	@Override
	public void output()
	{
		System.out.println(name+" "+rollno);
	}
}
public class Interface 
{
  public static void main(String[] args)
  {
	  B2 r = new B2();
	  r.input();
	  r.output();
  }
}

