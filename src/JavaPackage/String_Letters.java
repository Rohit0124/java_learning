package JavaPackage;
import java.util.Scanner;
public class String_Letters 
{
public static void main(String[]args)
{
	String s = "Hello Guys happy DIWALI ";
	int smLetters = 0,  capLetters = 0, totalLetters = 0, smWords = 0, capWords = 0;
	for(int i = 0; i<s.length(); i++)
	{
	 if(s.charAt(i) == ' ' || i == s.length() -1)
	 {
		 if(smLetters == totalLetters)
		 {
			 smWords++;
		 }
		 if(capLetters == totalLetters)
		 {
			 capWords++;
		 }
		 smWords = 0;
		 capLetters = 0;
		 totalLetters = 0;
	 }
	 else 
	 {
	    totalLetters++;
	    //    smallLetters
	    if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z')
	    {
	    	smLetters++;
	    }
	    
	    //    capLetters
	    if(s.charAt(i) >= 'A' && s.charAt(i) <= 'Z')
	    {
	    	capLetters++;
	    }
	 }
	}
	System.out.println("\ntotal Small words: " +smWords );
	System.out.println("\ntotal Capital words: " +capWords );
}
}
