package JavaPackage;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Scanner;

class Employee
{
	String name;
	String add;
	
	Employee(String name, String add)
	{
        this.add = add;
		this.name = name;
	}
	 
	 public String toString() {
		return "Name: "+ this.name + " , Address: "+this.add;
	 }
}
public class HashMapPrac 
{
    public static void main(String[] args)
   {
	    HashMap<Integer, Employee> employeeMap = new HashMap<>();
	    
	    int index = 0;
	    while(true) 
	    {
	    	Scanner sc = new Scanner(System.in);
	    	
	    	System.out.print("Press 'A' to Add, 'S' to Show: ");
	    	String choice = sc.nextLine();
	    	
	    	if (choice.equalsIgnoreCase(String.valueOf('A'))) 
	    	{
	    		System.out.print("Enter Name: ");
	    		String name = sc.nextLine();
	    		
	    		System.out.print("Enter Address: ");
	    		String address = sc.nextLine();
	    		
	    		employeeMap.put(index, new Employee(name, address));
	    	}
	    	
	    	else if(choice.equalsIgnoreCase(String.valueOf('S'))) 
	    	{
	    		 for (Entry<Integer, Employee> entry: employeeMap.entrySet())
	    			 {
	    				 int id = entry.getKey();
	    				 Employee r = entry.getValue();
	    				 System.out.println("ID:"+ id+ "," + r.toString());
	    			 }
	    		
	    	}
	    	index++;
	    }
	    
	    
   }
}

