package Practice;
/*
1)Declare an array
2)add value into  array
3)Find size of an array
4)read single value from an array
5)read multiple value from an array
*/
public class arraySingelDimension 
{
	/**
	void print() {
		int arr[]=new int[5];
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		arr[4]=50;
		
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
		
		for(int i=0;i<=arr.length-1;i++) {
		System.out.println(arr[i]);
		}
	}
	**/
	
	void dynamicarray() 
	{
		int dynarr[]= {90,80,70,60,50};
		for(int i=0;i<=dynarr.length-1;i++) 
		{
			System.out.println(dynarr[i]);
		}
	}
		
	void reversdynarr() 
	{
		int reversdynarr[]= {90,80,70,60,50};
		for(int i=reversdynarr.length-1;i>=0;i--)
        {
		System.out.println(reversdynarr[i]);
		}
			
	}
		
	

	public static void main(String[] args) 
   {
	/**	
	arraySingelDimension P= new arraySingelDimension();
	P.print();

	}
    **/
	arraySingelDimension X= new arraySingelDimension();
//		X.dynamicarray();
		X.reversdynarr();
   }
}




