package JavaPackage;

public class ArrayEmogi 
{
   public static void main(String[] args) 
   {
	 for(int i=1; i<=10; i++)                  
	    {
	    	for(int j=1; j<=10; j++)         
	    	{
	    		if(i==1 || j==1 || i==10 || j==10 || (i==3 && j==3) ||
	    		  (i==3 && j==8) ||  (i==7 && j==5) || (i==7 && j==6))                      // ( j=|) (i=__)
	    			System.out.print(" *");
	    		else
	    			System.out.print("  ");    	    		
	        }
	    	
	    	System.out.println();    	
     }
   } 
}
