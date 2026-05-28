package Methodoverriding.copy;
class fatherMine{
	void extraction(){
		System.out.println("father extract petroleum product from the mine");
	}
}
class childMine extends fatherMine{
   void extraction(){
	   System.out.println("child extract petrole, coal, gold in the mine");
	   super.extraction();
   }
}

public class mining {
	public static void main(String[] args) {
		
		childMine Obj= new childMine();
		Obj.extraction();
		
	}

}
