package Practice;

public class Circle {
	
	static double area() {
		int r=22;
		final double pi = 3.14;
		double result = pi*r*r;
		return result;
	}

	public static void main(String[] args) {
		double x = area();
		System.out.println("Area of circle is "+x);

	}

}
