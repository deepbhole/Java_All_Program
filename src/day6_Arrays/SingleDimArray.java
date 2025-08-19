package day6_Arrays;

/*
 	1.Declare an array
 	2.add values into array
 	3.Find size(length) of an array
 	4.read single value from an array
 	5.read multiple values from an array
 	
 */
public class SingleDimArray {

	public static void main(String[] args) {
		 
		//declaring array
		
		//Approach 1
		/*int a[] = new int [5];
		
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		*/
		
		//Approach 2
		
		int a[] = {100,200,300,400,500};
		
		//find length of an array
		System.out.println("length of an Array:" + a.length);
		
		//read single value from an array
		//System.out.println(a[4]);  //here 4 is index
		
		//reading all the values from array
		
		//Normal for loop   //i=<=4 i<5   i<=a.length-1  i<a.length   (n-1 formula for getting last value of an array)
		/*
		for(int i=0; i<a.length; i++ )
		{
			System.out.println(a[i]);
		}
		*/
		
		//enhanced for loop/ for..each loop
		for(int x:a)
		{
			System.out.println(x);
		}
		
		
	}

}
