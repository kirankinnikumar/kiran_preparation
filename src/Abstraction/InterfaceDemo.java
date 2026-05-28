package Abstraction;

interface Shape{
	int length = 10;// final and static
	int width = 20;// final and static
	
	//3 types of methods we can write inside interface
	
	void circle(); //abstract method(also called as unimplemented methods) & specifier for this method is public
	
	default void square() //default methods can have implemented body
	{
		System.out.println("this is square - default method");
	}
	
	static void rectangle()//static methods can have implemented body
	{
		System.out.println("this is rectangle - static method");
	}
}

public class InterfaceDemo 
{
	void circle() {
		System.out.println("this is circle - abstract method");
	}
	

	public static void main(String[] args) {
		

	}

}
