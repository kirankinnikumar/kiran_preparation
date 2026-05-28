package Abstraction;

interface Animal{
	void noise();
}

class dog implements Animal{
 public void noise() {
	 System.out.println("Bow bow");
 }
}

public class absMain {
	public static void main(String[] args) {
//		dog dogobj = new dog();
//		dogobj.noise();
//		Animal animalobj= new dog();
//		animalobj.noise();
		
		dog x= new dog();
		Animal Annobj=x;
		Annobj.noise();
		
	}

}
