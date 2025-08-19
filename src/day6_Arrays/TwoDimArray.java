package day6_Arrays;
/*
	1.Declare an array
	2.add values into array
	3.Find size(length) of an array
	4.read single value from an array
	5.read multiple values from an array
*/
public class TwoDimArray {

	public static void main(String[] args) {
		
		//declaring array
		//Approach 1 
		/*
		int a[][]=new int[3][2];
		int [][]a=new int[3][2];
		int []a[]=new int[3][2];
		
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=600;
		*/
		
		//Approach 2
		
		int a[][]= {
				   {100,200},
				   {300,400},
				   {500,600}
				   };
		
		//Find size of an array
		System.out.println("length of row:" + a.length);
		System.out.println("length of columns:" + a[0].length);
		
		//read single value from an array
		System.out.println(a[2][1]);
		
		//read all value from an array
		//Normal for loop
		/*
		for(int r=0; r<=2; r++)  //outer for loop
		{
			for(int c=0; c<=1; c++) //inner for loop
			{
				System.out.print(a[r][c]+" ");
			}
			System.out.println();
		}
		*/
		
		//enhanced for loop		

		for(int arr[]:a)
		{
			for(int x:arr)
			{
				System.out.print(x+" ");
			}
			System.out.println();
		}
		
		
			
		
		
	
	}

}
