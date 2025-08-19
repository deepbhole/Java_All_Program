package day17_Wrapper_DataCon_AccessMod;

public class AccessModifiers 
{
	@SuppressWarnings("unused")
	private int x=100;
	@SuppressWarnings("unused")
	private void m1()
	{
		System.out.println("This is m1");
	}
	
	protected int y=200;
	protected void m2()
	{
		System.out.println("This is m2");
	}
	
	 int z=300;
	 void m3()
	{
		System.out.println("This is m3");
	}
	
	public int w=400;
	void m4()
	{
		System.out.println("This is m4");
	}

}
