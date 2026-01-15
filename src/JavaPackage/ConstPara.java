package JavaPackage;

class D 
{
	int x,y;
     D(int a, int b)     //Parameterized const.
     {
    	  x=a; y=b;
     }
     D(int a, String b)     // second Parameterized const.
     {
    	  System.out.println(a+" "+b);
     }
     void show()
     {
    	 System.out.println(x+" "+y);
     }
}
public class ConstPara
{
	public static void main(String[] args)
	{
		 D  r = new D(100, 200);
		 D  sc = new D(10, "amit");
		r.show();
	}
}



/* NOTES:-
-A const.through which we can pass one or more parameters is called parameterized constructor.
-parameter means (Arguments), (special method), (special const.).
-hum 1 se jada parameterized const. bna sakte h lekin diff. parameter ya diff. values ho.
same same kr diya to overriding problem ho jayegi.
-primitive data type ko hi as a parameter hi pass kr sakte h parameterized const. se.
-Syntax   class A
          {
	          A(int x , string y)
	           {
		
	           }
           }
*/