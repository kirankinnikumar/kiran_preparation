package Oops;


class Amazon{
	void product() {
		System.out.println("product");
	}
}
class cust1{
	static void needproduct (Amazon a2) {
		a2.product();
		
	} 
}
public class Fedx {

	public static void main(String[] args) {
		Amazon a1=new Amazon();
		cust1.needproduct(a1);

	}
	
	

}
