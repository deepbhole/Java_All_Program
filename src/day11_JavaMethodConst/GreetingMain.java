package day11_JavaMethodConst;

public class GreetingMain {

	public static void main(String[] args)
	{
		Greetings gr = new Greetings();
		
		gr.m1();  //m1
		String s=gr.m2();  //m2
		System.out.println(s);
		
		gr.m3("John"); //3
		
		String var=gr.m4("David");
		System.out.println(var);


	}

}
