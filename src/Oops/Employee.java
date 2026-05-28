package Oops;

public class Employee {
	int empid;
	String empname;
	int salary;
	int deptno;
	
	/*Employee (int id,String name,int sal,int dno){
	
		empid=id;
		empname=name;
		salary=sal;
		deptno=dno;
			
	}*/
	
	void setdata(int id,String name,int sal,int dno) {
		
		empid=id;
		empname=name;
		salary=sal;
		deptno=dno;	
	}
	
	
	void display() {
		System.out.println(empid);
		System.out.println(empname);
		System.out.println(salary);
		System.out.println(deptno);
	}
	

	public static void main(String[] args) 
	{
	
		//Assigning value to class variables using object - first method 
		
		/*Employee emp1=new Employee(); //first employee
		emp1.empid=114397;
		emp1.name="Kiran";
		emp1.salary=25000;
		emp1.deptno=101020;
		emp1.display();
		
		Employee emp2=new Employee(); //second employee
		emp2.empid=77217;
		emp2.name="Meghaa";
		emp2.salary=50000;
		emp2.deptno=102100;
		emp2.display();*/
		
		
		
		//Assigning value to class variables using constructor - second method
		
		/*Employee emp1=new Employee(123,"Genious",70000,987);
		emp1.display();
		
		Employee emp2=new Employee(1321,"Kiran",80000,887);
		emp2.display();*/
				
		
		
		//Assigning value to class variables using method - third method
		
		Employee emp1 =new Employee();
		emp1.setdata(123,"Kiran",25000,77);
		emp1.display();
		
		Employee emp2 =new Employee();
		emp2.setdata(456,"Raj",33000,88);
		emp2.display();
				
	}

}
