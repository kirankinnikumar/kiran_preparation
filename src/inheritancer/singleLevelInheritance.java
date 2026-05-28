package inheritancer;
class father2
{
		void car()
		{
			System.out.println("2nd father's car");
		}
		
}
class child2 extends father2
{
		void bike()
		{
			System.out.println("2nd child bike");
		}
}
	
public class singleLevelInheritance 
{
	public static void main(String[] args) 
	{
		child2 obj2=new child2();
		obj2.bike();
		obj2.car();

	}
}
/*
o/p 
2nd child bike
1st father's car
*/

// why i'm getting multiLevelInheritence class implementation for singleLevelInheritance car method