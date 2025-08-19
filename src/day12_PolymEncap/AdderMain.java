package day12_PolymEncap;

public class AdderMain {

	public static void main(String[] args) {
		
		Adder ad= new Adder();
		
		ad.sum();           //Method 1
		ad.sum(100, 200);   //2
		ad.sum(10, 20.5);   //3
		ad.sum(10.5, 50);   //4
		ad.sum(100, 200, 15.5);  //5
		
		

	}

}
