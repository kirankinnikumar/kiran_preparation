package Practice;

 class A {

	int x;
		
}

 public class B{
	public static void main(String[] args) {
		A obj=new A();
		A obj1=new A();
		obj.x=10;
		obj1.x=20;
		System.out.println(obj.x);
		System.out.println(obj1.x);
		System.out.println(obj.x);
	}
}


