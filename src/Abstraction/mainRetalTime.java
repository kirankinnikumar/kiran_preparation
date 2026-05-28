package Abstraction;

interface Aanimal{
	void noise(); // By default this method will be public method
}

class cat implements Aanimal{
	public void noise() // noise method in Animal interface is public hence here also we need to specify as public specifier
	{
		System.out.println("Meoww meoooow");
	}
}

class doog implements Aanimal{
	public void noise() {
		System.out.println("bowbow bow bow");
	}
}

class snake implements Aanimal{
	public void noise() {
		System.out.println("busss bussssss");
	}
}

public class mainRetalTime {
	public static void main(String[] args) {
		cat c1  =new cat();
		doog d1  =new doog();
		snake s1=new snake();
		sam.animea(c1);
		sam.animea(d1);
		sam.animea(s1);
	}
	class sam{
		static void animea(Aanimal A1) {
			A1.noise();
		}
	}

}
