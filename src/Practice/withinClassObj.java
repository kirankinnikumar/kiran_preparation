package Practice;

class Demo{
	
	void add() {
	int r=22;
	final double pi=3.124;
	double result =pi*r*r;
	System.out.println(result);
	}
}
public class withinClassObj {
	
	public static void main(String[] args) {
		new Demo().add();

	}
}
