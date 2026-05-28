package Practice;

public class Example {

	    void display(int... numbers) {
	        System.out.println("Number of arguments: " + numbers.length);
	        for (int num : numbers) {
	            System.out.print(num + " ");
	        }
	        System.out.println();
	    }

	    public static void main(String[] args) {
	        Example ex = new Example();
	        ex.display(10);               // 1 argument
	        ex.display(10, 20, 30);       // 3 arguments
	        ex.display(1, 2, 3, 4, 5, 6); // 6 arguments
	    }

}




















