package Practice;

public class passbyReference {
	
	int a;
	int b;

	public static void main(String[] args) {
		passbyReference obj=new passbyReference();
		obj.a=1;
		obj.b=2;
		
		System.out.println("value of a="+obj.a);
		System.out.println("value of b="+obj.b);
		change(obj);
	
	}
	public static void change(passbyReference p) {
		p.a=3;
		p.b=4;
		System.out.println(p.a);
		System.out.println(p.b);
	}

}
