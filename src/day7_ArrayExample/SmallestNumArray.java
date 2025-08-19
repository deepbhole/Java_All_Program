package day7_ArrayExample;

public class SmallestNumArray {

	public static void main(String[] args) {
		 
		int a[]= {10,22,25,46,84};
		int lowest = a[0];
		for(int i=0; i<a.length; i++)
		{
			if(a[i]<lowest)
			{
				lowest = a[i];
			}			
		}
		System.out.println("Largest Number in array is:" + lowest);
		}

}
