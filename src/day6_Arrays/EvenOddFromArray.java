package day6_Arrays;

public class EvenOddFromArray {

	public static void main(String[] args) {
		
		int[] a = {1, 2, 3, 4, 5, 6};

           for (int i = 0; i < a.length; i++) 
           {
             if (a[i] % 2 == 0) 
             {
            	 System.out.println("Even numbers:" +a[i]);
                 
                
            }
             else if (a[i] % 2 != 0)
             {
            	 System.out.println("Odd numbers:" + a[i]);
               
                 
                 
             }

	}

}
}
