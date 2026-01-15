package JavaPackage;

public class String_1 {

	public static void main(String[] args) 
	{
		String s = "Happy Diwali ";
		int count= 0;
//		System.out.print(s.concat(" Guys "));
//		System.out.print(s);
		for(int i=0; i<s.length(); i++)
		{
			if(s.charAt(i) == ' ')           //total words
//			if(s.charAt(i) != ' ')          // total Alphabets
			{
				count++;	
			}
			System.out.print(s.charAt(i));
		}
		System.out.println("\ntotal aplha: "+count);
	} 
}
	
