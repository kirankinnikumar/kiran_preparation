package selinium;

public class Overloading {
	
	int a =1;
	int b=2;
	
	 void Add() 
	 {
		int a =1;
		int b=2;
		System.out.println(a+b);
	}
	 
	 void Add(int x, double y) 
	 {
		 
		 System.out.println(x*y);
			
		}
	 
	 void Add(int x, int y, int z) 
	 {
		 double sum=x+y+z;
		 System.out.println(sum);
			
		}
	 void Add(double x, int y) 
	 {
		 double a=x;
		 int b=y;
		 System.out.println(a+b);
			
		}

	public static void main(String[] args) {
		Overloading obj=new Overloading();
		
		obj.Add(); 
		obj.Add(10, 20.0);
		obj.Add(10, 20, 1);
		obj.Add(10.0, 30);
		
	}

}
