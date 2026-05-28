package Practice;

/*
 1)Declare an array
 2)add value into  array
 3)Find size of an array
 4)read single value from an array
 5)read multiple value from an array
 */

public class arrayMultiDimension {
	
	void multiDimension() {
	// Approach1
		/*
		int multarr[][]=new int [3][2];
		//or	int []multarr[]=new int [3][2];
		//or	int [][]multarr =new int [3][2];
		
		multarr[0][0]=10;
		multarr[0][1]=20;
		
		multarr[1][0]=40;
		multarr[1][1]=50;
		
		multarr[2][0]=70;
		multarr[2][1]=80;
		*/
	// Approach2
		int multarr[][]= {
				          {10,20},
				          {40,50},
				          {70,80}
				         };
   // 3)Find size of an array
		System.out.println("length of row "+ multarr.length);//length of row 3
		System.out.println("length of columns "+ multarr[0].length);//length of columns 2
  // 4)read single value from an array
		System.out.println( multarr[2][0]); //70
		
		/*
		 for(int r=0;r<=multarr.length-1;r++) 
		{
			for (int c=0;c<=multarr[r].length-1;c++) {
				System.out.print(multarr[r][c] +" ");	
			}
			System.out.println();
			
		}
		*/
		
		//enhanced for loop
		for (int arr[]:multarr) 
		{
			for (int x:arr) 
			{
				System.out.print(x+"  ");
			}
			System.out.println();
		}
		
	}
	

	public static void main(String[] args) {
		arrayMultiDimension c= new arrayMultiDimension();
		c.multiDimension();

	}

}

/** 
 *  10 20 
 *  40 50 
 *  70 80  
**/
