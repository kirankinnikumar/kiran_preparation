package arrayDay6;

public class ObjectArray {

	public static void main(String[] args) {
	
		Object a[]= {10,'w',"my name",44.4,true};
		for(Object x:a) {
			System.out.println(x);
			
		}
			
		for(int i=0;i<=a.length-1;i++) {
			System.out.println(a[i]);
		}

	}

}
