package JavaPackage;

public class ArrayRstar 
{
   public static void main(String[] args)
   {
	    
	    int n=1;

	    //print R
	    for(int i=1; i<=5; i++)              // row |     
	    {
	    	for(int j=1; j<=4; j++)          // col________
	    	{
	    		if(j==1 || i==1 || i==3 || (j==4  && i<=2) || i+j==n)    // // ( j=|) (i=__)
	    		System.out.print(" *");
	    		else
	    		System.out.print("  ");    	    		
	        }
	    	
	    	System.out.println();
	    	n=n+2;
        }
	    System.out.println();
	    
	    // print O
	    for(int i=1; i<=5; i++)                  
	    {
	    	for(int j=1; j<=4; j++)          
	    	{
	    		if(i==1 || j==1 || i==5 || j==4 )        // ( j=|) (i=__)
	    		System.out.print(" *");
	    		else
	    		System.out.print("  ");    	    		
	        }
	    	
	    	System.out.println();
	    	n=n+2;
        }
	    System.out.println();
	    
	    // print H
	    for(int i=1; i<=5; i++)                   
	    {
	    	for(int j=1; j<=4; j++)          
	    	{
	    		if(i==3 || j==1 || j==4)       // ( j=|) (i=__)
	    		System.out.print(" *");
	    		else
	    		System.out.print("  ");    	    		
	        }
	    	
	    	System.out.println();
	    	n=n+2;
        }
	    System.out.println();
	    
	    // print I
	    for(int i=1; i<=5; i++)                   
	    {
	    	for(int j=1; j<=4; j++)          
	    	{
	    		if(j==4)                       // ( j=|) (i=__)
	    		System.out.print(" *");
	    		else
	    		System.out.print(" ");    	    		
	        }
	    	
	    	System.out.println();
	    	n=n+2;
        }
	    System.out.println();
	    
	    // print T
	    for(int i=1; i<=5; i++)                  
	    {
	    	for(int j=1; j<=4; j++)         
	    	{
	    		if(i==1)                        // ( j=|) (i=__)
	    			System.out.print(" *");
	    		else if(j==3)
		    		System.out.print("* ");
	    		else
	    			System.out.print("  ");    	    		
	        }
	    	
	    	System.out.println();
	    	
        }
	    System.out.println();
	    
	    // print K
	    n=1;
	    for(int i=1; i<=5; i++)              // row |     
		    {
		    	for(int j=1; j<=4; j++)          // col________
		    	{
		    		if(j==1 || i+j==n || j==n || (j==4  && i<=1))        // ( j=|) (i=__)
		    		System.out.print(" *");
		    		else
		    		System.out.print("  ");    	    		
		        }
		    	
		    	System.out.println();
		    	n=n+2;
	        }
		    System.out.println();
   
   
//        // print U
	    for(int i=1; i<=5; i++)              // row |     
	    {
	    	for(int j=1; j<=4; j++)          // col________
	    	{
	    		if(j==1 || j==4 || i==5 )        // ( j=|) (i=__)
	    		System.out.print(" *");
	    		else
	    		System.out.print("  ");    	    		
	        }
	    	
	    	System.out.println();
	    	n=n+2;
        }
	    System.out.println();
   
	    
	 // print M
	    for(int i=1; i<=5; i++)              // row |     
		    {
		    	for(int j=1; j<=5; j++)          // col________
		    	{
		    		if(j==1 || j==5 || (i==3 && j==3) || (i==2 && j==2) || (i==2 && j==4))        // ( j=|) (i=__)
		    		System.out.print(" *");
		    		
		    		else
		    		System.out.print("  ");    	    		
		        }
		    	
		    	System.out.println();
		    	n=n+2;
	        }
		    System.out.println();
   
	    
	    // print A
	    for(int i=1; i<=5; i++)              // row |     
	    {
	    	for(int j=1; j<=5; j++)          // col________
	    	{
	    		if(i==1 && j==3 || i==3 && j==2 || i==5 && j==1 || i==3 && j== 4 || i==5 && j==5 || i==3 && j==3 || (i==2&&j==3) || (i==4&&j==4))        // ( j=|) (i=__)
	    			System.out.print(" *");
	    		else if ((i==2&&j==2) || (i==4&&j==1))
	    			System.out.print("  *");
	    		else
	    			System.out.print("  ");    	    		
	        }
	    	
	    	System.out.println();
	    	n=n+2;
        }
	    System.out.println();
		    
		    // print A
		    for(int i=1; i<=5; i++)              // row |     
		    {
		    	for(int j=1; j<=4; j++)          // col________
		    	{
		    		if(i==1 || j==1 || i==3 || j==4)        // ( j=|) (i=__)
		    		System.out.print(" *");
		    		else
		    		System.out.print("  ");    	    		
		        }
		    	
		    	System.out.println();
		    	n=n+2;
	        }
		 System.out.println();

        // print R
	    n=1;
	    for(int i=1; i<=5; i++)              // row |     
	    {
	    	for(int j=1; j<=4; j++)          // col________
	    	{
	    		if(j==1 || i==1 || i==3 || (j==4  && i<=2) || i+j==n)    // // ( j=|) (i=__)
	    		System.out.print(" *");
	    		else
	    		System.out.print("  ");    	    		
	        }
	    	
	    	System.out.println();
	    	n=n+2;
        }
	    System.out.println();
   }
}
   
	    


