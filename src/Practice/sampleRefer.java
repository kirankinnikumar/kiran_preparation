package Practice;

public class sampleRefer {

	int y=80;
	static void cool (sampleRefer s2) 
	{
	System.out.println(s2.y);
	}
	
	public static void main ( String [ ] args) 
	{
	sampleRefer s1 = new sampleRefer();
	System.out.println(s1.y);
	cool(s1);
	} 
}