package Oops;

public class constructor {
	int empid;
	String empname;
	int empsal;
	constructor(int empid,String empname,int empsal){
		
		this.empid=empid;
		this.empname=empname;
		this.empsal=empsal;
	}
	
	public static void main(String[] args) {
		
		constructor obj=new constructor(9743,"Kavya",70);
		System.out.println(obj.empid);
		System.out.println(obj.empname);
		System.out.println(obj.empsal);
	}

}
