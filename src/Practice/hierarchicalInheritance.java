package Practice;

public class hierarchicalInheritance {
	
	public static void main(String[] args) {
	sister sisobj = new sister();
	sisobj.goldProperty();
	sisobj.sisHouse();
	mySelf myobj = new mySelf();
	myobj.goldProperty();
	myobj.myNewSite();
  }
}

class parentFather{
	void goldProperty(){
		System.out.println("father earned gold");
	}
}

class sister extends parentFather {
	
	void sisHouse() {
		System.out.println("sister's owning house");
	}
	
}
class mySelf extends parentFather{
	void myNewSite() {
		System.out.println("i'm owning ");
	}
}

