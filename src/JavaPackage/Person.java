package JavaPackage;

public class Person 
{     //similar properties of a person
    int age=21; 
    int weight=52;
   String color="brown";

     //similar behaviors of a person
void eat()
{
	System.out.println("i am eating");
}
void sleep()
{
	System.out.println("i am sleeping");
}
public static void main(String[] args)
{
	// object
	Person r = new Person();
	System.out.println(r.age);
	System.out.println(r.weight);
	System.out.println(r.color);
	
	r.eat();  r.sleep();
	
}
}

 /* Notes:- Class is a group of elements having common properties and behaviors.
 Class is a virtual part, iske liye koi bhi memory create nhi hoti,
yaha pr hum kisi ki bhi common property & behavior ko define kr sakte h, 
usi common property & behavior ko represent krta h class (jaise Person ki class),
object hota h real part jiske throgh hum common property & behavior ko access krte h,*/


