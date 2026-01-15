package JavaPackage;

class A1   // class A
{
	int a; String name;
	 void A()          // constructor class
   {
	 a=0; name=null;  
   }
   void show()
   {
	   System.out.print(a+" "+name);
   }
}
public class ConstructorA 
{
	public static void main(String[] args)
	{
		A1 r= new A1();
		r.show();
	}
}








/*  NOTES:-
-Constructor is a special type of method whose name is same as class name.
-The main purpose of constructor is initialize the ogject.
-Every java class has a constructor.
-A constructor is autometically called at the time of object create.
-A const. never contain any return type include void.
-object banane ke new class Bnate h (like class A1). 
-SYNTAX:-  class A
          {
	          A()
	          {
	        	  
	          }
           }
 */