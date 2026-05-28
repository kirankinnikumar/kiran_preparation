package Oops;

public class Simply {

	int a;
	int b;
	
	int Sum(int x,int y) 
	{
		a=x;
		b=y;
		int Z =a+b;
		return Z;
		
	}
	public static void main(String[] args) 
	{
		//1)method without parameter 
		Simply Samobj=new Simply();
		/*Samobj.a=10;
		Samobj.b=20;
		Samobj.Sum();*/
		
		//2)method with parameter
		/*Samobj.Sum(1, 10);*/
		
		//3)method with return type
		int result=Samobj.Sum(2, 20);
		System.out.println(result);
				
	}
}


