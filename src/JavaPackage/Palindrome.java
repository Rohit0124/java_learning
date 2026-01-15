package JavaPackage;

import java.util.Scanner;

public class Palindrome {     // 121, 11, 101, 999 etc

	 public static void main(String[] args) {
		 
	        int n = 121, rev = 0, temp = n;
		  
	        while(temp != 0)
	        {
	            rev = rev * 10 + temp % 10;
	            temp /= 10;
	        }

	        if(rev == n) 
	        	System.out.println("Palindrome");
	        else 
	        	System.out.println("Not Palindrome");
	        
//                          OR
//	        System.out.println(rev == n ? "Palindrome" : "Not");
	    }
}
