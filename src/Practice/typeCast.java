package Practice;

class Demo1
{
	int a=10;
}

class mass extends Demo1
{
	void Disp() 
	{
		System.out.println("Hey it's disp method");
	}
}

public class typeCast {
	
	public static void main(String[] args) {
		
		Demo1 D1 = new mass();
		((mass) D1).Disp();
					
	}
    

}


