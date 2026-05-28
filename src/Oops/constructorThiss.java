package Oops;

public class constructorThiss {
	
	    int a=10;
	    void add(){
	    int a=2;
	    System.out.println(a);
	    System.out.println(this.a);
	    
	    }
	    public static void main(String[]args){

	    	constructorThiss X=new constructorThiss();
	        X.add();
	    }
}


