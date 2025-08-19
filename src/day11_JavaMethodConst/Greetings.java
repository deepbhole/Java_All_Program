package day11_JavaMethodConst;

public class Greetings {
	
	//No parameters No Return Value
	
	void m1()
	{
		System.out.println("Hello Java........");
	}
	
	//No parameters Return Value
	String m2()
	{
		return("Hello how are you....");
		
	}
	
	//Take parameters No Return Value
	void m3(String name)
	{
		System.out.println("Hello "+name);
	}
	
	//Take parameters & Return Value
	String m4(String name)
	{
		return("Hello "+ name);
	}

}
