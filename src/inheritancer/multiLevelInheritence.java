package inheritancer;

class grandpa {
	   void site() {
 	System.out.println("grang father property");
 }
	
}
class father extends grandpa{
	void car() {
		System.out.println("1st father's car");
	}
	
}
class child extends father{
	void bike(){
		System.out.println("child bike");
	}
}
public class multiLevelInheritence {
	
	public static void main(String[] args) {
		child obj=new child();
		obj.site();
		obj.car();
		obj.bike();
	
	}
}

