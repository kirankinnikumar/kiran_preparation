package Practice;

public class switchCase {

	public static void main(String[] args) {
		String name = "h";

		switch (name) {
		    case "Meghana":
		        System.out.println("My wife");
		        break;
		    case "Kumar":
		        System.out.println("My dad");
		        break;
		    case "Suvi":
		        System.out.println("My Mom");
		        break;
		     case "Kiran":
		    	 System.out.println("it's me");
		    	 break;
		     case "KIRAN":
		    	 System.out.println("2nd version of KIRAN");
		    	 break;
		     case "Nothing":
		    	 System.out.println("out of family");
		        break;
		        
		    default:
		        System.out.println("Invalid name");
		}

	}

}
