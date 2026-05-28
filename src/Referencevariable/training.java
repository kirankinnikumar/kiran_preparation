package Referencevariable;

public class training {

		int java_mock;
		static String ins_name = "Spider man";
		
		public static void main(String[] args) 
		{
		training t1 =new training ( );
		System.out.println(t1);
		System.out.println("before assigning value "+t1.java_mock);
		t1.java_mock=1;
		System.out.println(t1.java_mock);
		training t2 =new training ( );
		System.out.println(t2);
		System.out.println("before assigning value "+t2.java_mock);
		t2.java_mock=2;
		System.out.println(t2.java_mock);
		t2.java_mock=1;
		System.out.println(t1.java_mock);
		}
		
}

