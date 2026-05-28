package Methodoverriding.copy;
class whatsApp_v1{
	void status() {
		System.out.println("status with text");
	}
}
class whatsApp_v2 extends whatsApp_v1{
	void status() {
		System.out.println("status with text, image, video");
	}
}
public class whatsApp {
	public static void main(String[] args) {
		whatsApp_v2 obj = new whatsApp_v2();
		obj.status();

	}
}
