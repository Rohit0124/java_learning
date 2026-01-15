package JavaPackage;

//class A
//{
//	  private int value;           // data hinding.
//	  void setvalue(int x)         // abstraction 
//	  {
//		 value = x;               // value = 10.
//	  }
//
//    public int getvalue()
//    {
//	     return value;                // return value 10.
////	 return ++value;          // for update the value
//    }
//}
//public class encapsulation
//{
//    public static void main(String[] args)
//    {
//	  A r = new A();
//	  r.setvalue(10);
//	  System.out.print(r.getvalue());;
//    }
//}


//class A
//{
//	private String name;         // data hinding.
//	void set(String str)         // abstraction 
//	{
//		name =str;               // name = Rohit.
//	}
//
//  public String get()
//  {
//	    return name;                      // return name Rohit.
////	return (String)name;          // for update the value
//  }
//}
//
//public class encapsulation
//{
//   public static void main(String[] args)
//   {
//	    A r = new A();
//	    r.set("Rohit");
//	    System.out.print(r.get());
//   }
//}



//class A 
//{
//   private String name;
//
//
//   public void setName(String name)
//   { 
//	   this.name = name; 
//   }
//   
//   public String getName()
//   {
//	   return name; 
//   }
//}
//
//public class encapsulation 
//{
// public static void main(String[] args) 
// {
//     A r = new A();
//     r.setName("Rohit"); 
//     System.out.println("Name= " + r.getName());
// }
//}

// 1 diff between class & abstr class, 2 abst class vs interface

class Person1 
{	
    private String name;
    private int age;

    public void setName(String name)
    {
	    this.name = name; 
    }
    public String getName()
    {
	    return name; 
    }

    public void setAge(int age) 
    {
	    this.age = age; 
    }
    public int getAge() 
    { 
	    return age; 
    } 
}
public class encapsulation 
{	
    public static void main(String[] args)
    {
        Person1 r = new Person1();
        r.setName("Rohit");
        r.setAge(20);
        System.out.println("Name: " + r.getName());
        System.out.println("Age: " + r.getAge());
    }
}
