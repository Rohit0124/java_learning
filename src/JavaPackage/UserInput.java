package JavaPackage;
	
import java.util.Scanner;


public class UserInput 
{
		
		public UserInput m1()
		{
			System.out.println("UserInput.m1()");
			return new UserInput();
		}
		public UserInput m2()
		{
			System.out.println("UserInput.m2()");
			return new UserInput();
		}
		public String m3()
		{
			System.out.println("UserInput.m3()");
			return "Hii";
		}

		public void m4()
		{
			System.out.println("UserInput.m4()");
		}
		public static void main(String[] args) 
		{
			
			UserInput obj= new UserInput();
			
//			Scanner sc = new Scanner(System.in);
//			System.out.println("Enter: ");
//			String n = sc.next();
//			char ch = n.charAt(0);
			
//			char ch =  sc.next().charAt(0);
//			
//			System.out.println(ch);
			
		obj.m1().m2().m3().length();
			
		}
}
