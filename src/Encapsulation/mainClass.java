package Encapsulation;

class Simple{
   private int a=10;
   
   int getA() {
     return a;
   }
   void setA(int acc) {
	   a=acc;   
   }	
}

public class mainClass {
	public static void main(String[] args) {
		Simple S1=new Simple();
		int x=S1.getA();
		System.out.println(x);
		S1.setA(18);
		int xafter=S1.getA();
		System.out.println(xafter);
	}
}
