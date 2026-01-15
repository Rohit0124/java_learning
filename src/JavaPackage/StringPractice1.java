package JavaPackage;

public class StringPractice1 
{
	public static void main(String[] args)
	{
		String a = "Rohit kumar Mathur";
		String b = "Rohit kumar Mathur";
		System.out.println(a);
		
		System.out.println("Replace space: "+a.replaceAll(" ", "_"));
		System.out.println("Replace word: "+a.replaceAll("kumar ", ""));
		System.out.println("Check Equal?: "+a.equals(b));
		System.out.println("check string start by: "+a.startsWith("Rohit"));
		System.out.println("check string end by: "+a.endsWith("mathur"));
		System.out.println("check length of string : "+a.length());
		System.out.println("check index of char: "+a.indexOf('h'));
		System.out.println("to repeat string : "+a.repeat(2));
		System.out.println("Point to char: "+a.charAt(4));            // point to alpha
		System.out.println(a.compareTo(b));
		System.out.println("remove space: "+a.trim());
		System.out.println("convert in lowercase: "+a.toLowerCase());
		System.out.println("convert in uppercase: "+a.toUpperCase());
		System.out.println("word exist or not: "+a.contains("Kumar"));
		System.out.println(a.split(" ")[0]);
		System.out.println("Joint String: "+a.concat(b));
		System.out.println("igonred case: "+a.equalsIgnoreCase(b));    // ignored Case(upper or lower)
		System.out.println("Check Equal: "+a == b);  
		System.out.println("start string by: "+a.substring(3));        // start by index substitude string
		System.out.println("start string to where to: "+a.substring(6,10));     // starts kahan se kahan tak
	}
}