package JavaPackage;

class Animals
{
    void display1()
    {
	   System.out.println("Eating...");
    }
}
class Cats extends Animals
{
       void display2()
    {
	System.out.println("Running...");
    }
}

class Baby extends Animals
{
    void display3()
    {
	   System.out.println("Playing...");
    }
}
public class Inheritance1 
{

	public static void main(String[] args)
	{
		Baby r = new Baby();
		r.display1();     //method of animal
		r.display1();     //method of cat
		r.display3();     //method of babycat

	}

}
/*NOTES:-
-When we Construct a new class from existing class in such a way that the 
 new class access all the feature & properties of existing class called inheritance.
-Java extends keyword is used to perform inheritance.
-it provides code reusability.
-we can't access private members of class through inheritance.
-a sub class contains all the fetures of Super class so we should create the object of sub class.
-method overriding only possible through inheritance.
-SYNTAX   class A         // Super or Parent class
          {
            ------
          }
          class B extends A      //Sub or Child class
          {
            ------
          }


-Object hamesh Sub class ka banta hai.
*/

