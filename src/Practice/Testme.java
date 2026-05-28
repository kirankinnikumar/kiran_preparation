package Practice;

public interface Testme {
	public void disp();
	public void text();
}

 abstract class nanu implements Testme{

	@Override
	public void disp() {
		System.out.println("Hello disp method");
		
	}
	public abstract void text();
	
}
 class nanu2 extends  nanu{
	 public void text() {
			System.out.println("I'm text method");
			
		}

 }
 class mainme{
	 public static void main(String []args) {
		 nanu2 x=new nanu2();
		 x.disp();
		 x.text();
		 
	 }
 }
