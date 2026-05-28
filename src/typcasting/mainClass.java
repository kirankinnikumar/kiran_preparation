package typcasting;

class C1{
	void disp() {
		System.out.println("hey c1 class disp method");
	}
}
class C2 extends C1{
	void disp2(){
		System.out.println("hey c2 class disp2 method");
	}
}

public class mainClass {
	public static void main(String[] args) {
		C1 obj=new C2();
		C2 objc2 = (C2) obj;
		objc2.disp();
		objc2.disp2();
		
	}

}
