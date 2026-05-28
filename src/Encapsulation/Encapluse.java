package Encapsulation;

class subway{
	
	private int accno;
	private String name;
	
	public int getAccno() {
		return accno;
	}
	public void setAccno(int accno) {
		this.accno = accno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}
public class Encapluse {
	public static void main(String[] args) {
		subway obj = new subway();
		obj.setAccno(1234);
		obj.setName("Kirana");
		System.out.println(obj.getAccno());
		System.out.println(obj.getName());
	}
	
}

