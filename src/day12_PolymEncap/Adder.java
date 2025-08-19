package day12_PolymEncap;

public class Adder 
{
	int a=10,b=20,c=30;
	
	void sum() //1
	{
		System.out.println(a+b);
	}
	
	void sum(int x, int y) //2
	{
		System.out.println(x+y);
	}
	void sum(int x, double y) //3
	{
		System.out.println(x+y);
	}
	void sum(double x, int y) //4
	{
		System.out.println(x+y);
	}
	void sum(int x, int y, double z)  //5
	{
		System.out.println(x+y+z);
	}

}
