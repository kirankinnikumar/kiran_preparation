package Practice;

public class Sample {
	int y=80;
	static void cool (Sample s2) {
		System.out.println(s2);
	}
	public static void main(String[] args) {
		Sample s1=new Sample();
		System.out.println(s1.y);
		cool(s1);
		
	}	
	
	
}
