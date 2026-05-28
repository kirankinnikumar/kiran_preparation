package Trial;

class sam {
	void disp3() {
	System.out.println("super class Displaying disp1 method");
	}	
}
class Trial2 extends sam{
	void disp3() {
	System.out.println("displaying disp2 method");
	super.disp3();
    }
}
public class trialCalss1 {
	public static void main(String[] args) {
	Trial2 X = new Trial2();
	X.disp3();
	}
}
