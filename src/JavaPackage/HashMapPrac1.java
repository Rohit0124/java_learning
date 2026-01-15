package JavaPackage;

import java.util.HashMap;
import java.util.Map.Entry;

class Employee1
{
	String name;
	String add;
	
	Employee1(String name, String add)
	{
        this.add = add;
		this.name = name;
	}
	 
	 public String toString() 
	 {
		return "Name: "+ this.name + " , Address: "+this.add;
	 }
}
public class HashMapPrac1
{
    public static void main(String[] args)
   {
	    HashMap<Integer, Employee1> employeeMap = new HashMap<>();
	    employeeMap.put(1, new Employee1("Vivek", "Synergy"));
	    employeeMap.put(2, new Employee1("Amit", "Synergy"));
	    employeeMap.put(3, new Employee1("Vishal", "Synergy"));
	    employeeMap.put(4, new Employee1("Harsh", "Synergy"));
	    
	 for (Entry<Integer, Employee1> entry: employeeMap.entrySet())
	 {
		 int id = entry.getKey();
		 Employee1 r = entry.getValue();
		 System.out.println("ID: "+ id+ ", " + r.toString());
	 }
	 
   }
}