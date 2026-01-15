package JavaPackage;

public class TypeCasting        // - Convert one datatypes in anothers datatypes.
{
	public static void main(String[] args)
	{
		
	     // Implicit TypeCasting.  - it convert small data type in large data types by automatically.
		 int a = 10;
		 double b = a;
		 System.out.println(b);
		 
		 
	    // Explicit TypeCasting.   - it convert large data in small data types by mannual.
		double c = 20.5;
		int d = (int)c;
		System.out.println(d);
		
		
		// convert string to int. 
		String s ="77";
		int e = Integer.parseInt(s);
		System.out.println(e);
		
		// convert string to double.
		String st ="107.5";
		double h = Double.parseDouble(st);
		System.out.println(h);
		
		// convert int to float.
		int o = 47;
		float f = (float)o;
		System.out.println(f);
		
		System.out.println();            // for space
		
		// convert string to char.
		String str = "Rohit";
		char ch[] = str.toCharArray();
		
		for(int i=0; i<ch.length; i++)
		{
			System.out.println(ch[i]);
			if (ch[i] == 'i') 
			{
				System.out.println("char i exist at indexof : "+ i);    // element exit or not in array.
			}
			
		}
		
		System.out.println("exit in string: "+str.contains("i"));
		
	}
   
}
