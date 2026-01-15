package JavaPackage;

class OverLoadingA 
{
    void add()
    {
    	int a=10,b=20, c;
    	c=a+b;
    	System.out.println(c);
    }
    
    void add(int x,int y)
    {
    	int c;
    	c=x+y;
    	System.out.println(c);
    }
    
    void add(int x, double y)
    {
    	double c;
    	c=x+y;
    	System.out.println(c);
}
   public static void main(String[] args)
   {
	   OverLoadingA r = new  OverLoadingA();
	   r.add();  r.add(30,80);  r.add(24,12.5);
   }
}

