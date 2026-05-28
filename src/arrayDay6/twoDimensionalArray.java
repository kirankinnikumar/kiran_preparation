package arrayDay6;

public class twoDimensionalArray {

	/*
	 * 1) Declare an array 2) add values into array 3) Find length of an array 4)
	 * read single value from an array 5) read multiple values from an array
	 */
	public static void main(String[] args) {
		// 1) Declare an array
		// approach1
		/*
		 * int a[][]=new int[3][2]; a[0][0]=10; a[0][1]=20;
		 * 
		 * a[1][0]=30; a[1][1]=40;
		 * 
		 * a[2][0]=50; a[2][1]=60;
		 */

		// approach2
		int a[][] = { { 10, 20 }, 
					  { 30, 40 }, 
					  { 50, 60 } 
					};

		// Find size of array
		System.out.println("length of row " + a.length);
		System.out.println("length of column " + a[1].length);

		// read single value from an array
		System.out.println(a[2][1]);

		// how to read all the data from an 2 dimension array
		//represents row number
		for (int i = 0; i <= a.length - 1; i++) {
			//represents column number
			for (int j = 0; j <= a[0].length - 1; j++) {
				System.out.print(a[i][j]+" ");

			}
			System.out.println();

		}
		
		//enhanced for loop
		for(int arr[]:a) {
			for(int x:arr) {
				System.out.print(x+" ");
			}
			System.out.println();
		}
		

	}

}
