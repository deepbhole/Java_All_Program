package day5_loops;

public class CountNumOfDigit {

	public static void main(String[] args) {
		
		int num=1234;
		
		int count=0;
		
		while(num>0)
		{
			num=num/10;
			count++;
		}
		System.out.println("Number of digit:" + count);
	}

}
