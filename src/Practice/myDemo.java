package Practice;

public class myDemo {
		int a =10 ;
		void add()
		{
		int a= 20;
		System.out.println (a);
		System.out.println (this.a);
		} 
		
		public static void main ( String [ ] args) {
			myDemo obj=new myDemo();
			obj.add();
		}
}

