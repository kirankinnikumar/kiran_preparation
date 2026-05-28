package arrayDay6;

public class SingleDimensionArray {

	public static void main(String[] args) {
		// Array intialization

		// Approach
		/*
		 * int[] a = new int[5]; a[0]=123; a[1]=234; a[2]=345; a[3]=456; a[4]=567;
		 * System.out.println(a[4]);
		 */
		int a[] = { 10, 20, 30, 40, 50 };

		// find the lenght of an array
		System.out.println(a.length);

		// read single value from an array
		System.out.println(a[0]);

		// read all the data from an array
		for (int i = 0; i <= a.length - 1; i++) {
			System.out.print(a[i] + " ");
		}

		System.out.println();

		// enhanced for loop or / for each loop
		for (int x : a) {
			System.out.print(x + " ");
		}
		

	}

}
