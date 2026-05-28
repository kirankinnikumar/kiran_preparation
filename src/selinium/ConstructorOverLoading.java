package selinium;

public class ConstructorOverLoading {
	
	int a;
	int b;
	double c;
	
	ConstructorOverLoading()
	{
		a=10;
		b=20;
		c=30;
		
	}
	
    ConstructorOverLoading(int x, int y)
    {
		a=x;
		b=y;
		
	}
    
    ConstructorOverLoading(int x, int y, double z)
    {
		a=x;
		b=y;
		c=z;
	}
	
    void add() 
    {
    	System.out.println(a);
    	System.out.println(b);
    	System.out.println(c);
    }
    
	public static void main(String[] args) {
		
//		ConstructorOverLoading constobj=new ConstructorOverLoading();
//		ConstructorOverLoading constobj=new ConstructorOverLoading(1,2);
		ConstructorOverLoading constobj=new ConstructorOverLoading(1,2,3.0);
		constobj.add();

	}

}
