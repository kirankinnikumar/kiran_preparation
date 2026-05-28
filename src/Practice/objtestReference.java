package Practice;

public class objtestReference {
	int a;
	int b;
	public void call(objtestReference obj1) {
		
		System.out.println(obj1.a);
		System.out.println(obj1.b);
	}

	public static void main(String[] args) {
		objtestReference obj = new objtestReference();		
		obj.a=10;
		obj.b=20;
		obj.call(obj);

	}

}