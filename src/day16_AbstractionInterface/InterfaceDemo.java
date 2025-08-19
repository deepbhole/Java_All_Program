package day16_AbstractionInterface;

interface Shape
{
	int length=10;   //final & Static
	int width=20;    ////final & Static
	
	void circle();     //abstract method (not body)
	
	default void squre()
	{
		System.out.println("This is squre...default method");
	}
	
	static void rectangel()
	{
		System.out.println("this is rectangle  - static method");
	}
}

public class InterfaceDemo implements Shape 
{
	public void circle()
	{
		System.out.println("This is circle....abstract method");
	}
	void triangle()
	{
		System.out.println("This is triangle....");
	}
	int x=100, y=200;
	

	public static void main(String[] args)
	{
		//Scenario 1
		//InterfaceDemo id =new InterfaceDemo();
		//id.circle();  //abstract
		//id.squre();   //default
		//Shape.rectangel(); //static method can directly access from interface
		//System.out.println(Shape.length);
		//System.out.println(Shape.width);
		
		//Scenario 1
		
		Shape sh = new InterfaceDemo();
		sh.circle();   //abstract
		sh.squre();    //default
		
		Shape.rectangel(); //static method can directly access from interface
		//sh.triangle();  //we cannot access through interface 
		//id.triangle();
		System.out.println(Shape.length*Shape.width); //accessing static variables directly
		//System.out.println(sh.x+sh.y);  //we cannot access 
	}

}
