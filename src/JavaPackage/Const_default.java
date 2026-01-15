package JavaPackage;

 class C
{
   int a;  String b;  boolean c;
   void A()   // default
   {
	   a=100; b="Amit"; c=true;
   }
   void disp()
   {
	   System.out.print(a+" "+b+" "+c);
   }
}
  public class Const_default
{
	  public static void main(String[] args)
	  {
	   C r =new C();
	    r.disp();
	  }
}
  
  

  




/*  NOTES:-
-A default const. which does not have any parameter is called default const.
-default value of int=0; String=null; boolean=false.
-Syntax:-  class A
           {
            	A(-)    //   no any parameter  or  default const.
	         {
		
	         }
           }
*/