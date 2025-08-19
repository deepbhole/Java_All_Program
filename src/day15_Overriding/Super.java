package day15_Overriding;

public class Super 
{
	String color = "white";
	
	void eat()
	{
		System.out.println("Eating......");
	}

}
class Dog extends Super
{
	String color = "black";
	
	void displayColor()
	{
		System.out.println(super.color);
	}
	
	void eat()
	{
		//System.out.println("Eating bread......");
		super.eat();
	}
}
 
