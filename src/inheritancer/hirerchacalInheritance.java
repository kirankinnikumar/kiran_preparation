package inheritancer;

class parentHirerchacal{
	void dadIceCream() {
	System.out.println("dad is having ice cream");
	}
}

class childBoy1Hirerchacal extends parentHirerchacal{
	void childBoy1() {
		System.out.println("boy child is having pencil");
	}
}

class childGirl2Hirerchacal extends parentHirerchacal{
	void childGirl2() {
		System.out.println("girl child is having pen");
	}
}

public class hirerchacalInheritance {
	public static void main(String[] args) {
	childBoy1Hirerchacal ObjBoyChild = new childBoy1Hirerchacal();
	ObjBoyChild.childBoy1();
	ObjBoyChild.dadIceCream();
	childGirl2Hirerchacal ObjGirlChild = new childGirl2Hirerchacal();
	ObjGirlChild.childGirl2();
	ObjGirlChild.dadIceCream();
	}
}