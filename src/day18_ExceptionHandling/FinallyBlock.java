package day18_ExceptionHandling;

public class FinallyBlock {

	@SuppressWarnings("null")
	public static void main(String[] args) {

		System.out.println("Program is started...");

		//String s="welcome";
		String s=null;

		try
		{
			System.out.println(s.length());
		}
		catch(Exception e)
		{
			System.out.println("catch block Handled exception.....");
			System.out.println(e.getMessage());
		}
		finally
		{
			System.out.println("You entered inio finally block.....");
		}

		System.out.println("Program finished.........");

	}

}
