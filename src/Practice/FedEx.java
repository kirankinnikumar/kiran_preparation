package Practice;


public	class FedEx 
	{
	    public static void main (String[]args)
	    {
	    Amazon a1 = new Amazon( );
	    System.out.println(a1);
	    Cust1.needproduct(a1);
	    } 
	    
	}
	class Amazon 
	{
	    void product()
	    {
	    System.out.println("product");
	    } 
	}
	class Cust1
	{
	    static void needproduct(Amazon a2) 
	    {
	    a2.product();
	    System.out.println(a2);
	    } 
	}


